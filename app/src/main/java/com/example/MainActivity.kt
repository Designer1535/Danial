package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Repeat
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.audio.GermanSpeechRecognizer
import com.example.audio.GermanTtsManager
import com.example.core.configureAppCheck
import com.example.data.course.StudyPlanAction
import com.example.data.course.CourseCatalog
import com.example.data.course.MockExamLevel
import com.example.data.course.Speaker
import com.example.data.local.AppDatabase
import com.example.data.local.ExtrasPreferencesStore
import com.example.data.local.LearnerProfileStore
import com.example.data.local.MockExamProgressStore
import com.example.data.local.ProgressBackupHelper
import com.example.data.local.ProgressRepository
import com.example.notifications.DailyReminderHelper
import com.example.ui.MainViewModel
import com.example.ui.MainViewModelFactory
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ChapterFlowScreen
import com.example.ui.screens.CharactersScreen
import com.example.ui.screens.CourseMapScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReviewScreen
import com.example.ui.screens.RoadmapPreviewScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.StudyPlanScreen
import com.example.ui.screens.UnitDetailScreen
import com.example.ui.screens.ai.AiRoleplayScreen
import com.example.ui.screens.cafe.Cafe3dLessonScreen
import com.example.ui.screens.call.VideoCallScreen
import com.example.ui.screens.exams.MockExamSessionScreen
import com.example.ui.screens.exams.MockExamsHubScreen
import com.example.ui.screens.speaking.FalouSpeakingStudioScreen
import com.example.ui.screens.story.StoryModeScreen
import com.example.ui.auth.signOutGoogle
import com.example.data.cloud.CloudSyncRepository
import com.example.ui.theme.DeutschSafarTheme
import androidx.credentials.CredentialManager
import androidx.compose.runtime.key
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val ROUTE_MAP = "course_map"
private const val ROUTE_REVIEW = "review_queue"
private const val ROUTE_ROLEPLAY = "ai_roleplay"
private const val ROUTE_AI_CHAT = "ai_chat"
private const val ROUTE_EXAMS = "mock_exams"
private const val ROUTE_STUDY_PLAN = "study_plan"
private const val ROUTE_CHARACTERS = "characters"
private const val ROUTE_STORY_MODE = "story_mode"
private const val ROUTE_VIDEO_CALL = "video_call"
private const val ROUTE_SPEAKING_STUDIO = "speaking_studio"
private const val ROUTE_PROFILE = "profile_settings"
private const val ROUTE_UNIT = "unit/{unitId}"
private const val ROUTE_SCENE_3D = "scene3d/{sceneId}"
private const val ROUTE_MOCK_EXAM = "mock_exam/{examId}"

private data class BottomNavDest(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val bottomDestinations = listOf(
    BottomNavDest(ROUTE_MAP, "Course", Icons.Rounded.Map, Icons.Outlined.Map, "nav_map"),
    BottomNavDest(ROUTE_REVIEW, "Review", Icons.Rounded.Repeat, Icons.Outlined.Repeat, "nav_review"),
    BottomNavDest(ROUTE_ROLEPLAY, "3D", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_roleplay"),
    BottomNavDest(ROUTE_EXAMS, "Exams", Icons.Rounded.Assignment, Icons.Outlined.Assignment, "nav_exams"),
    BottomNavDest(ROUTE_PROFILE, "Profile", Icons.Rounded.Person, Icons.Outlined.Person, "nav_profile")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Step 1: Configure Firebase App Check with launch intent before any UI or ViewModels.
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        val db = AppDatabase.getInstance(applicationContext)
        val repository = ProgressRepository(db.deutschDao())

        setContent {
            DeutschSafarApp(repository = repository)
        }
    }
}

@Composable
private fun DeutschSafarApp(repository: ProgressRepository) {
    val context = LocalContext.current
    val viewModel: MainViewModel = viewModel(factory = MainViewModelFactory(repository))
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val bannerMessage by viewModel.lastBannerMessage.collectAsStateWithLifecycle()

    val ttsManager = remember(context) { GermanTtsManager(context) }
    val speechRecognizer = remember(context) { GermanSpeechRecognizer(context) }
    val mockExamStore = remember(context) { MockExamProgressStore(context) }
    val extrasStore = remember(context) { ExtrasPreferencesStore(context) }
    val learnerStore = remember(context) { LearnerProfileStore(context) }
    val mockRecords by mockExamStore.records.collectAsStateWithLifecycle()
    val extrasState by extrasStore.state.collectAsStateWithLifecycle()
    val learnerState by learnerStore.state.collectAsStateWithLifecycle()
    val passedA2MocksCount = remember(mockRecords) { mockExamStore.passedCount(MockExamLevel.A2, mockRecords) }
    val passedB1MocksCount = remember(mockRecords) { mockExamStore.passedCount(MockExamLevel.B1, mockRecords) }
    val appScope = rememberCoroutineScope()

    LaunchedEffect(uiState.userStats.currentStreak) {
        if (extrasStore.grantBonusFreezeIfEligible(uiState.userStats.currentStreak)) {
            viewModel.showBannerMessage("7-day streak bonus! You earned +1 Streak Freeze.")
        }
    }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            val s = extrasStore.state.value
            extrasStore.setReminder(true, s.reminderHour, s.reminderMinute)
            DailyReminderHelper.scheduleDailyReminder(context, s.reminderHour, s.reminderMinute)
            viewModel.showBannerMessage(
                "Daily reminder set for ${ExtrasPreferencesStore.formatTime(s.reminderHour, s.reminderMinute)}!"
            )
        } else {
            val s = extrasStore.state.value
            extrasStore.setReminder(false, s.reminderHour, s.reminderMinute)
            viewModel.showBannerMessage("Notifications blocked — use 'Save Calendar Reminder (.ics)' instead.")
        }
    }

    val exportIcsLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/calendar")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        appScope.launch {
            val s = extrasStore.state.value
            val ics = DailyReminderHelper.buildIcsCalendar(s.reminderHour, s.reminderMinute)
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(ics.toByteArray(Charsets.UTF_8))
                    } ?: error("Could not open file.")
                }
            }
            if (result.isSuccess) {
                viewModel.showBannerMessage("Calendar reminder saved! Open the .ics file to add it to your calendar.")
            } else {
                viewModel.showBannerMessage("Could not save calendar file. Please try again.")
            }
        }
    }

    val exportBackupLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        appScope.launch {
            val result = runCatching {
                val json = ProgressBackupHelper.buildBackupJson(context, mockExamStore, extrasStore)
                withContext(Dispatchers.IO) {
                    context.contentResolver.openOutputStream(uri)?.use { out ->
                        out.write(json.toByteArray(Charsets.UTF_8))
                    } ?: error("Could not open file.")
                }
            }
            if (result.isSuccess) {
                viewModel.showBannerMessage("Progress backup saved successfully!")
            } else {
                viewModel.showBannerMessage("Backup failed: ${result.exceptionOrNull()?.localizedMessage ?: "error"}")
            }
        }
    }

    val importBackupLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        appScope.launch {
            val result = runCatching {
                val raw = withContext(Dispatchers.IO) {
                    context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                        ?: error("Could not read file.")
                }
                ProgressBackupHelper.restoreFromBackupJson(context, raw, mockExamStore, extrasStore).getOrThrow()
            }
            result.onSuccess { summary ->
                val s = extrasStore.state.value
                if (s.reminderEnabled) {
                    DailyReminderHelper.scheduleDailyReminder(context, s.reminderHour, s.reminderMinute)
                } else {
                    DailyReminderHelper.cancelDailyReminder(context)
                }
                viewModel.showBannerMessage(
                    "Backup restored: ${summary.unitsRestored} units, ${summary.reviewsRestored} reviews, ${summary.mockExamsRestored} mock exams."
                )
            }.onFailure { err ->
                viewModel.showBannerMessage("Could not restore backup: ${err.localizedMessage ?: "invalid file"}")
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            ttsManager.shutdown()
            speechRecognizer.destroy()
        }
    }

    val darkTheme = when (uiState.userStats.darkModeSetting) {
        "LIGHT" -> false
        "DARK" -> true
        else -> isSystemInDarkTheme()
    }

    DeutschSafarTheme(darkTheme = darkTheme) {
        var showSplash by remember { mutableStateOf(true) }
        val isFirebaseReady = remember(context) {
            runCatching { FirebaseApp.getApps(context).isNotEmpty() }.getOrDefault(false)
        }
        var currentFirebaseUser by remember {
            mutableStateOf(
                if (isFirebaseReady) runCatching { Firebase.auth.currentUser }.getOrNull() else null
            )
        }
        val credentialManager = remember(context) {
            runCatching { CredentialManager.create(context) }.getOrNull()
        }
        val cloudRepo = remember(context) { CloudSyncRepository(context) }

        DisposableEffect(isFirebaseReady) {
            if (!isFirebaseReady) {
                return@DisposableEffect onDispose {}
            }
            val auth = runCatching { Firebase.auth }.getOrNull() ?: return@DisposableEffect onDispose {}
            val authListener = FirebaseAuth.AuthStateListener { firebaseAuth ->
                currentFirebaseUser = firebaseAuth.currentUser
            }
            auth.addAuthStateListener(authListener)
            onDispose {
                auth.removeAuthStateListener(authListener)
            }
        }

        val uid = currentFirebaseUser?.uid
        val passedUnitsCountForSync = uiState.unitProgress.values.count { it.isPassed }

        LaunchedEffect(
            uid,
            uiState.userStats.totalXp,
            uiState.userStats.currentStreak,
            uiState.userStats.dailyGoalXp,
            learnerState.activeProfile.startingLevel,
            learnerState.activeProfile.name,
            passedUnitsCountForSync,
            passedA2MocksCount,
            passedB1MocksCount
        ) {
            if (uid.isNullOrBlank()) return@LaunchedEffect
            val displayName = learnerState.activeProfile.name.ifBlank {
                currentFirebaseUser?.displayName.orEmpty().ifBlank { "Learner" }
            }
            cloudRepo.upsertProfile(
                displayName = displayName,
                email = currentFirebaseUser?.email,
                photoUrl = currentFirebaseUser?.photoUrl?.toString(),
                startingLevel = learnerState.activeProfile.startingLevel,
                totalXp = uiState.userStats.totalXp,
                currentStreak = uiState.userStats.currentStreak,
                dailyGoalXp = uiState.userStats.dailyGoalXp,
                passedUnitsCount = passedUnitsCountForSync,
                passedA2Mocks = passedA2MocksCount,
                passedB1Mocks = passedB1MocksCount
            )
        }

        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        val showBottomBar = bottomDestinations.any { it.route == currentRoute }
        val snackbarHostState = remember { SnackbarHostState() }

        LaunchedEffect(bannerMessage) {
            val msg = bannerMessage ?: return@LaunchedEffect
            snackbarHostState.showSnackbar(msg)
            viewModel.clearBannerMessage()
        }

        key(uid ?: "signed_out") {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                        bottomDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val dueCount = if (dest.route == ROUTE_REVIEW) uiState.dueReviewItems.size else 0
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    if (!selected) {
                                        navController.navigate(dest.route) {
                                            popUpTo(ROUTE_MAP) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                },
                                icon = {
                                    BadgedBox(
                                        badge = {
                                            if (dueCount > 0) {
                                                Badge { Text("$dueCount") }
                                            }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    }
                                },
                                label = { Text(dest.label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(if (showBottomBar) innerPadding else androidx.compose.foundation.layout.PaddingValues())
            ) {
                NavHost(
                    navController = navController,
                    startDestination = ROUTE_MAP
                ) {
                    composable(ROUTE_MAP) {
                        CourseMapScreen(
                            uiState = uiState,
                            learnerName = learnerState.activeProfile.name,
                            startingLevel = learnerState.activeProfile.startingLevel,
                            passedA2MocksCount = passedA2MocksCount,
                            passedB1MocksCount = passedB1MocksCount,
                            onOpenUnit = { unitId -> navController.navigate("unit/$unitId") },
                            onOpenReview = {
                                navController.navigate(ROUTE_REVIEW) {
                                    popUpTo(ROUTE_MAP) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onOpenCafe3d = { navController.navigate("scene3d/cafe") },
                            onOpenMockExams = {
                                navController.navigate(ROUTE_EXAMS) {
                                    popUpTo(ROUTE_MAP) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            onOpenStudyPlan = { navController.navigate(ROUTE_STUDY_PLAN) },
                            onOpenCharacters = { navController.navigate(ROUTE_CHARACTERS) },
                            onOpenStoryMode = { navController.navigate(ROUTE_STORY_MODE) },
                            onOpenVideoCall = { navController.navigate(ROUTE_VIDEO_CALL) },
                            onOpenSpeakingStudio = { navController.navigate(ROUTE_SPEAKING_STUDIO) },
                            onOpenAiRoleplay = { navController.navigate(ROUTE_AI_CHAT) }
                        )
                    }
                    composable(ROUTE_SPEAKING_STUDIO) {
                        FalouSpeakingStudioScreen(
                            ttsManager = ttsManager,
                            speechRecognizer = speechRecognizer,
                            onAwardXp = { xp, msg -> viewModel.awardBonusXp(xp, msg) },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(ROUTE_VIDEO_CALL) {
                        VideoCallScreen(
                            ttsManager = ttsManager,
                            speechRecognizer = speechRecognizer,
                            remainingAiToday = learnerState.remainingAiToday,
                            dailyAiLimit = learnerState.dailyAiLimit,
                            onAiTurnUsed = {
                                learnerStore.recordAiTurnUsed()
                                extrasStore.incrementAiTurns()
                            },
                            onAwardXp = { xp, msg -> viewModel.awardBonusXp(xp, msg) },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(ROUTE_STORY_MODE) {
                        StoryModeScreen(
                            ttsManager = ttsManager,
                            speechRecognizer = speechRecognizer,
                            remainingAiToday = learnerState.remainingAiToday,
                            dailyAiLimit = learnerState.dailyAiLimit,
                            onAiTurnUsed = {
                                learnerStore.recordAiTurnUsed()
                                extrasStore.incrementAiTurns()
                            },
                            onAwardXp = { xp, msg -> viewModel.awardBonusXp(xp, msg) },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(ROUTE_CHARACTERS) {
                        CharactersScreen(
                            ttsManager = ttsManager,
                            onOpen3dStage = { navController.navigate("scene3d/cafe") },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(ROUTE_STUDY_PLAN) {
                        StudyPlanScreen(
                            unitProgress = uiState.unitProgress,
                            mockRecords = mockRecords,
                            onAction = { action ->
                                when (action) {
                                    is StudyPlanAction.OpenUnit -> navController.navigate("unit/${action.unitId}")
                                    is StudyPlanAction.OpenScene3d -> navController.navigate("scene3d/${action.sceneId}")
                                    is StudyPlanAction.OpenMockExam -> navController.navigate("mock_exam/${action.examId}")
                                    StudyPlanAction.OpenReview -> navController.navigate(ROUTE_REVIEW) {
                                        popUpTo(ROUTE_MAP) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                    StudyPlanAction.OpenExamsHub -> navController.navigate(ROUTE_EXAMS) {
                                        popUpTo(ROUTE_MAP) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                    StudyPlanAction.OpenAiRoleplay -> navController.navigate(ROUTE_AI_CHAT)
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(ROUTE_REVIEW) {
                        ReviewScreen(
                            uiState = uiState,
                            onGradeItem = { key, remembered -> viewModel.gradeReviewItem(key, remembered) },
                            onOpenA2Unit = { navController.navigate("unit/A2_1") }
                        )
                    }
                    composable(ROUTE_ROLEPLAY) {
                        RoadmapPreviewScreen(
                            onOpenA2Unit = { navController.navigate("unit/A2_1") },
                            onOpenScene3d = { sceneId -> navController.navigate("scene3d/$sceneId") },
                            onOpenAiRoleplay = { navController.navigate(ROUTE_AI_CHAT) },
                            onOpenStoryMode = { navController.navigate(ROUTE_STORY_MODE) },
                            onOpenVideoCall = { navController.navigate(ROUTE_VIDEO_CALL) }
                        )
                    }
                    composable(ROUTE_AI_CHAT) {
                        AiRoleplayScreen(
                            ttsManager = ttsManager,
                            speechRecognizer = speechRecognizer,
                            remainingAiToday = learnerState.remainingAiToday,
                            dailyAiLimit = learnerState.dailyAiLimit,
                            onTurnAwarded = {
                                learnerStore.recordAiTurnUsed()
                                extrasStore.incrementAiTurns()
                                viewModel.awardBonusXp(5)
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(ROUTE_EXAMS) {
                        MockExamsHubScreen(
                            records = mockRecords,
                            passedA2Count = passedA2MocksCount,
                            passedB1Count = passedB1MocksCount,
                            onStartExam = { examId -> navController.navigate("mock_exam/$examId") }
                        )
                    }
                    composable(
                        route = ROUTE_MOCK_EXAM,
                        arguments = listOf(navArgument("examId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val examId = backStackEntry.arguments?.getString("examId") ?: "a2_mock_1"
                        MockExamSessionScreen(
                            examId = examId,
                            ttsManager = ttsManager,
                            speechRecognizer = speechRecognizer,
                            onExamFinished = { summary ->
                                mockExamStore.recordAttempt(summary)
                                val xp = if (summary.passedAllSkills) 100 else 25
                                val msg = if (summary.passedAllSkills) {
                                    "Mock exam passed (60%+ in all 4 skills)! +100 XP"
                                } else {
                                    "Mock exam submitted — review your mistakes below. +25 XP"
                                }
                                viewModel.awardBonusXp(xp, msg)
                                summary.mistakes.forEach { m ->
                                    viewModel.recordWrongAnswer(
                                        itemKey = "mock_${examId}_${m.question.id}",
                                        unitId = examId.uppercase(),
                                        category = "Mock ${m.question.skill.englishName}",
                                        prompt = m.question.promptEnglish,
                                        hintRomanUrdu = m.question.passageGerman.orEmpty(),
                                        correctAnswer = m.correctAnswer,
                                        userAnswer = m.userAnswer,
                                        explanationRomanUrdu = m.question.explanationEnglish
                                    )
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(
                        route = ROUTE_SCENE_3D,
                        arguments = listOf(navArgument("sceneId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val sceneId = backStackEntry.arguments?.getString("sceneId") ?: "cafe"
                        Cafe3dLessonScreen(
                            sceneId = sceneId,
                            ttsManager = ttsManager,
                            speechRecognizer = speechRecognizer,
                            onAwardXp = { xp, msg -> viewModel.awardBonusXp(xp, msg) },
                            onRecordMistake = { key, category, prompt, correct, userWrong, explanation ->
                                viewModel.recordWrongAnswer(
                                    itemKey = key,
                                    unitId = "SCENE_3D_${sceneId.uppercase()}",
                                    category = category,
                                    prompt = prompt,
                                    hintRomanUrdu = "",
                                    correctAnswer = correct,
                                    userAnswer = userWrong,
                                    explanationRomanUrdu = explanation
                                )
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable(ROUTE_PROFILE) {
                        val cloudVoicesEnabled by ttsManager.cloudVoicesEnabled.collectAsStateWithLifecycle()
                        val voiceSource by ttsManager.voiceSource.collectAsStateWithLifecycle()
                        val activeSpeaker by ttsManager.activeSpeaker.collectAsStateWithLifecycle()
                        val isSpeaking by ttsManager.isSpeaking.collectAsStateWithLifecycle()
                        val lastVoiceNotice by ttsManager.lastVoiceNotice.collectAsStateWithLifecycle()
                        val cacheStats by ttsManager.cacheStats.collectAsStateWithLifecycle()

                        LaunchedEffect(Unit) {
                            ttsManager.refreshCacheStats()
                        }

                        val passedUnitsCount = uiState.unitProgress.values.count { it.isPassed }
                        val badges = remember(
                            uiState.userStats,
                            passedUnitsCount,
                            passedA2MocksCount,
                            passedB1MocksCount,
                            extrasState.aiTurnsCompleted
                        ) {
                            ExtrasPreferencesStore.computeBadges(
                                stats = uiState.userStats,
                                passedUnits = passedUnitsCount,
                                passedA2Mocks = passedA2MocksCount,
                                passedB1Mocks = passedB1MocksCount,
                                aiTurnsCompleted = extrasState.aiTurnsCompleted
                            )
                        }

                        ProfileScreen(
                            uiState = uiState,
                            cloudVoicesEnabled = cloudVoicesEnabled,
                            voiceSource = voiceSource,
                            activeSpeaker = activeSpeaker,
                            isSpeaking = isSpeaking,
                            lastVoiceNotice = lastVoiceNotice,
                            cacheStats = cacheStats,
                            extras = extrasState,
                            learnerState = learnerState,
                            badges = badges,
                            onUpdateLearnerName = { newName ->
                                learnerStore.updateActiveName(newName)
                                viewModel.showBannerMessage("Name updated to ${newName.trim()}.")
                            },
                            onUpdateStartingLevel = { level ->
                                learnerStore.updateStartingLevel(level)
                                viewModel.showBannerMessage("Starting level set to $level — all progress kept!")
                            },
                            onSwitchLearnerProfile = { profileId ->
                                learnerStore.switchProfile(profileId)
                                val name = learnerStore.state.value.activeProfile.name
                                viewModel.showBannerMessage("Switched learner to $name.")
                            },
                            onAddLearnerProfile = { name, level, email ->
                                learnerStore.addLearnerProfile(name = name, startingLevel = level, email = email)
                                val label = if (email.isNotBlank()) " ($email)" else ""
                                viewModel.showBannerMessage("Registered local profile for $name$label.")
                            },
                            onLocalLoginByEmail = { email ->
                                val ok = learnerStore.signInLocalByEmail(email)
                                if (ok) {
                                    val name = learnerStore.state.value.activeProfile.name
                                    viewModel.showBannerMessage("Logged in to local profile: $name.")
                                }
                                ok
                            },
                            googleEmail = currentFirebaseUser?.email,
                            googlePhotoUrl = currentFirebaseUser?.photoUrl?.toString(),
                            onSignOutGoogle = {
                                val cm = credentialManager
                                if (cm != null && isFirebaseReady) {
                                    signOutGoogle(
                                        credentialManager = cm,
                                        scope = appScope,
                                        onSignOutComplete = {
                                            currentFirebaseUser = null
                                            viewModel.showBannerMessage("Signed out of Google account.")
                                        }
                                    )
                                } else {
                                    currentFirebaseUser = null
                                }
                            },
                            onSetDarkMode = { mode -> viewModel.setDarkModeSetting(mode) },
                            onSetDailyGoal = { goal -> viewModel.setDailyGoalXp(goal) },
                            onUseStreakFreeze = {
                                if (extrasStore.consumeFreezeForToday()) {
                                    viewModel.protectStreakWithFreeze("Streak Freeze activated! Your streak is safe today.")
                                }
                            },
                            onToggleReminder = { enabled ->
                                if (enabled) {
                                    val needsPerm = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                        ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.POST_NOTIFICATIONS
                                        ) != PackageManager.PERMISSION_GRANTED
                                    if (needsPerm) {
                                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    } else {
                                        extrasStore.setReminder(true, extrasState.reminderHour, extrasState.reminderMinute)
                                        DailyReminderHelper.scheduleDailyReminder(
                                            context,
                                            extrasState.reminderHour,
                                            extrasState.reminderMinute
                                        )
                                        viewModel.showBannerMessage(
                                            "Daily reminder set for ${ExtrasPreferencesStore.formatTime(extrasState.reminderHour, extrasState.reminderMinute)}!"
                                        )
                                    }
                                } else {
                                    extrasStore.setReminder(false, extrasState.reminderHour, extrasState.reminderMinute)
                                    DailyReminderHelper.cancelDailyReminder(context)
                                    viewModel.showBannerMessage("Daily reminder turned off.")
                                }
                            },
                            onChangeReminderTime = { hour, minute ->
                                extrasStore.setReminder(extrasState.reminderEnabled, hour, minute)
                                if (extrasState.reminderEnabled) {
                                    DailyReminderHelper.scheduleDailyReminder(context, hour, minute)
                                }
                            },
                            onExportCalendarIcs = {
                                exportIcsLauncher.launch("FalconDeutsch_Daily_Reminder.ics")
                            },
                            onExportBackupJson = {
                                exportBackupLauncher.launch("FalconDeutsch_Backup.json")
                            },
                            onImportBackupJson = {
                                importBackupLauncher.launch(arrayOf("application/json", "text/plain", "*/*"))
                            },
                            onOpenAiRoleplay = { navController.navigate(ROUTE_AI_CHAT) },
                            onToggleCloudVoices = { enabled -> ttsManager.setCloudVoicesEnabled(enabled) },
                            onClearVoiceCache = { ttsManager.clearVoiceCache() },
                            onPreviewVoice = { speaker, slow ->
                                val sample = when (speaker) {
                                    Speaker.SARA -> "Hallo! Ich bin Sara, deine Deutschlehrerin. Lass uns zusammen lernen!"
                                    Speaker.ALI -> "Guten Morgen! Ich bin Ali und ich wohne jetzt in Berlin."
                                    Speaker.HERR_WEBER -> "Willkommen im Büro, Herr Ali. Schön, dass Sie pünktlich sind!"
                                    Speaker.LENA -> "Hallo! Ich bin Lena. Möchtest du einen Kaffee oder ein Stück Kuchen?"
                                    Speaker.OMAR -> "Hey, ich bin Omar aus der Werkstatt. Lass uns das Auto zusammen prüfen!"
                                    Speaker.BRUNO -> "Brumm! Ich bin Bruno. Pass gut auf der, die und das auf!"
                                }
                                ttsManager.speak(sample, speaker = speaker, slow = slow)
                            },
                            onStopVoice = { ttsManager.stop() }
                        )
                    }
                    composable(
                        route = ROUTE_UNIT,
                        arguments = listOf(navArgument("unitId") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val unitId = backStackEntry.arguments?.getString("unitId") ?: "A2_1"
                        val chapterFlow = CourseCatalog.chapterFlowFor(unitId)
                        if (chapterFlow != null) {
                            ChapterFlowScreen(
                                chapter = chapterFlow,
                                progress = uiState.unitProgress[unitId],
                                dueOldMistakes = uiState.dueReviewItems,
                                ttsManager = ttsManager,
                                speechRecognizer = speechRecognizer,
                                onMarkLearnDone = { viewModel.markLearnCompleted(unitId) },
                                onMarkPracticeDone = { viewModel.markPracticeCompleted(unitId) },
                                onRecordWrongAnswer = { key, category, prompt, correct, userWrong, explanation ->
                                    viewModel.recordWrongAnswer(
                                        itemKey = key,
                                        unitId = unitId,
                                        category = category,
                                        prompt = prompt,
                                        hintRomanUrdu = "",
                                        correctAnswer = correct,
                                        userAnswer = userWrong,
                                        explanationRomanUrdu = explanation
                                    )
                                },
                                onGradeOldMistake = { key, remembered ->
                                    viewModel.gradeReviewItem(key, remembered)
                                },
                                onRecordTestOutcome = { scorePct, weakTags, onDone ->
                                    viewModel.recordChapterTestOutcome(unitId, scorePct, weakTags, onDone)
                                },
                                onBack = { navController.popBackStack() }
                            )
                        } else {
                            UnitDetailScreen(
                                unitId = unitId,
                                progress = uiState.unitProgress[unitId],
                                ttsManager = ttsManager,
                                speechRecognizer = speechRecognizer,
                                onMarkCompleted = { section, xp ->
                                    viewModel.markSectionCompleted(unitId, section, xp)
                                },
                                onRecordWrongAnswer = { question, userWrong ->
                                    viewModel.recordWrongAnswer(
                                        itemKey = "${unitId}_${question.id}",
                                        unitId = unitId,
                                        category = question.sectionLabel,
                                        prompt = question.promptRomanUrdu,
                                        hintRomanUrdu = question.germanContext,
                                        correctAnswer = question.options.getOrElse(question.correctIndex) { "" },
                                        userAnswer = userWrong,
                                        explanationRomanUrdu = question.explanationRomanUrdu
                                    )
                                },
                                onSubmitTestScore = { scorePct, onDone ->
                                    viewModel.recordUnitTestResult(unitId, scorePct, onDone)
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
        } // end key(uid)

        AnimatedVisibility(
            visible = !showSplash && isFirebaseReady && currentFirebaseUser == null,
            exit = fadeOut(tween(320))
        ) {
            AuthScreen(
                onAuthSuccess = {
                    currentFirebaseUser = if (isFirebaseReady) {
                        runCatching { Firebase.auth.currentUser }.getOrNull()
                    } else null
                    val gName = currentFirebaseUser?.displayName?.trim().orEmpty()
                    if (gName.isNotBlank() && learnerState.activeProfile.name == "Learner") {
                        learnerStore.updateActiveName(gName)
                    }
                    viewModel.showBannerMessage("Welcome${if (gName.isNotBlank()) ", $gName" else ""}! Synced with Google.")
                }
            )
        }

        AnimatedVisibility(
            visible = !showSplash && (!isFirebaseReady || currentFirebaseUser != null) && !learnerState.onboardingCompleted,
            exit = fadeOut(tween(320))
        ) {
            OnboardingScreen(
                onComplete = { name, startingLevel, score ->
                    learnerStore.completeOnboarding(name, startingLevel, score)
                    val targetRoute = when (startingLevel) {
                        "A1" -> "unit/A1_0"
                        "A2" -> "unit/A2_1"
                        else -> ROUTE_MAP
                    }
                    if (targetRoute != ROUTE_MAP) {
                        viewModel.showBannerMessage("Welcome, $name! Starting at $startingLevel — Falco is ready.")
                    } else {
                        viewModel.showBannerMessage("Welcome, $name! Starting level set to $startingLevel.")
                    }
                }
            )
        }

        AnimatedVisibility(
            visible = showSplash,
            exit = fadeOut(tween(380))
        ) {
            SplashScreen(onFinished = { showSplash = false })
        }
    }
}
