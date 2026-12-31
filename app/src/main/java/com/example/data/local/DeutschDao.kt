package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DeutschDao {
    @Query("SELECT * FROM unit_progress")
    fun observeAllUnitProgress(): Flow<List<UnitProgressEntity>>

    @Query("SELECT * FROM unit_progress WHERE unitId = :unitId LIMIT 1")
    suspend fun getUnitProgress(unitId: String): UnitProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUnitProgress(progress: UnitProgressEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllUnitProgressIgnore(items: List<UnitProgressEntity>)

    @Query("SELECT * FROM user_stats WHERE id = 1 LIMIT 1")
    fun observeUserStats(): Flow<UserStatsEntity?>

    @Query("SELECT * FROM user_stats WHERE id = 1 LIMIT 1")
    suspend fun getUserStats(): UserStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserStats(stats: UserStatsEntity)

    @Query("SELECT * FROM review_items ORDER BY nextReviewAt ASC, box ASC")
    fun observeAllReviewItems(): Flow<List<ReviewItemEntity>>

    @Query("SELECT * FROM review_items WHERE nextReviewAt <= :nowMs ORDER BY nextReviewAt ASC, box ASC")
    fun observeDueReviewItems(nowMs: Long): Flow<List<ReviewItemEntity>>

    @Query("SELECT * FROM review_items WHERE itemKey = :key LIMIT 1")
    suspend fun getReviewItem(key: String): ReviewItemEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReviewItem(item: ReviewItemEntity)

    @Query("DELETE FROM review_items WHERE itemKey = :key")
    suspend fun deleteReviewItem(key: String)
}
