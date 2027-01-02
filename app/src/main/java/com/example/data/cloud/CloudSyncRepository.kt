package com.example.data.cloud

import android.content.Context
import androidx.annotation.Keep
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

@Keep
@IgnoreExtraProperties
data class UserProfileCloud(
    val userId: String = "",
    val displayName: String = "Learner",
    val email: String? = null,
    val photoUrl: String? = null,
    val startingLevel: String = "A1",
    val totalXp: Long = 0L,
    val currentStreak: Long = 0L,
    val dailyGoalXp: Long = 50L,
    val passedUnitsCount: Long = 0L,
    val passedA2Mocks: Long = 0L,
    val passedB1Mocks: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class UnitProgressCloud(
    val userId: String = "",
    val unitId: String = "",
    val bestTestScore: Long = 0L,
    val completedStages: Long = 0L,
    val passed: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

class CloudSyncRepository(private val db: FirebaseFirestore) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    fun observeProfile(): Flow<UserProfileCloud?> = flow {
        val uid = requireUserId()
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snapshot ->
                    if (!snapshot.exists()) null
                    else snapshot.toObject(UserProfileCloud::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    suspend fun upsertProfile(
        displayName: String,
        email: String?,
        photoUrl: String?,
        startingLevel: String,
        totalXp: Int,
        currentStreak: Int,
        dailyGoalXp: Int,
        passedUnitsCount: Int,
        passedA2Mocks: Int,
        passedB1Mocks: Int
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}"
        return try {
            val uid = requireUserId()
            val safeName = displayName.trim().ifBlank { "Learner" }.take(60)
            val safeLevel = startingLevel.uppercase().takeIf { it in setOf("A1", "A2", "B1") } ?: "A1"
            val safeGoal = dailyGoalXp.coerceIn(10, 1000).toLong()
            val docRef = db.collection("users").document(uid)
            docPath = docRef.path

            val existing = docRef.get().await()
            if (!existing.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "email" to email?.take(120),
                    "photoUrl" to photoUrl?.take(500),
                    "startingLevel" to safeLevel,
                    "totalXp" to totalXp.coerceAtLeast(0).toLong(),
                    "currentStreak" to currentStreak.coerceAtLeast(0).toLong(),
                    "dailyGoalXp" to safeGoal,
                    "passedUnitsCount" to passedUnitsCount.coerceIn(0, 500).toLong(),
                    "passedA2Mocks" to passedA2Mocks.coerceIn(0, 100).toLong(),
                    "passedB1Mocks" to passedB1Mocks.coerceIn(0, 100).toLong(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.set(payload).await()
            } else {
                val updates = mapOf(
                    "displayName" to safeName,
                    "email" to email?.take(120),
                    "photoUrl" to photoUrl?.take(500),
                    "startingLevel" to safeLevel,
                    "totalXp" to totalXp.coerceAtLeast(0).toLong(),
                    "currentStreak" to currentStreak.coerceAtLeast(0).toLong(),
                    "dailyGoalXp" to safeGoal,
                    "passedUnitsCount" to passedUnitsCount.coerceIn(0, 500).toLong(),
                    "passedA2Mocks" to passedA2Mocks.coerceIn(0, 100).toLong(),
                    "passedB1Mocks" to passedB1Mocks.coerceIn(0, 100).toLong(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null }
                docRef.update(updates).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun syncUnitProgress(
        unitId: String,
        bestTestScore: Int,
        completedStages: Int,
        passed: Boolean
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/unitProgress/$unitId"
        return try {
            val uid = requireUserId()
            require(unitId.isNotBlank() && unitId.length <= 40) { "Invalid unitId" }
            val docRef = db.collection("users").document(uid)
                .collection("unitProgress").document(unitId)
            docPath = docRef.path
            val existing = docRef.get().await()
            if (!existing.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "unitId" to unitId,
                    "bestTestScore" to bestTestScore.coerceIn(0, 100).toLong(),
                    "completedStages" to completedStages.coerceIn(0, 10).toLong(),
                    "passed" to passed,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            } else {
                docRef.update(
                    mapOf(
                        "bestTestScore" to bestTestScore.coerceIn(0, 100).toLong(),
                        "completedStages" to completedStages.coerceIn(0, 10).toLong(),
                        "passed" to passed,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }
}
