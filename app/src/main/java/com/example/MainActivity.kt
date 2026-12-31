package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Repeat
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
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
import com.example.data.course.CourseCatalog
import com.example.data.course.Speaker
import com.example.data.local.AppDatabase
import com.example.data.local.ProgressRepository
import com.example.ui.MainViewModel
import com.example.ui.MainViewModelFactory
import com.example.ui.screens.ChapterFlowScreen
import com.example.ui.screens.CourseMapScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReviewScreen
import com.example.ui.screens.RoadmapPreviewScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.UnitDetailScreen
import com.example.ui.theme.DeutschSafarTheme

private const val ROUTE_MAP = "course_map"
private const val ROUTE_REVIEW = "review_queue"
private const val ROUTE_ROLEPLAY = "ai_roleplay"
private const val ROUTE_PROFILE = "profile_settings"
private const val ROUTE_UNIT = "unit/{unitId}"

private data class BottomNavDest(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val bottomDestinations = listOf(
    BottomNavDest(ROUTE_MAP, "Course", Icons.Rounded.Map, Icons.Outlined.Map, "nav_map"),
    BottomNavDest(ROUTE_REVIEW, "Revision", Icons.Rounded.Repeat, Icons.Outlined.Repeat, "nav_review"),
    BottomNavDest(ROUTE_ROLEPLAY, "AI Chat", Icons.Rounded.AutoAwesome, Icons.Outlined.AutoAwesome, "nav_roleplay"),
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
                            onOpenUnit = { unitId -> navController.navigate("unit/$unitId") },
                            onOpenReview = {
                                navController.navigate(ROUTE_REVIEW) {
                                    popUpTo(ROUTE_MAP) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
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
                            onOpenA2Unit = { navController.navigate("unit/A2_1") }
                        )
                    }
                    composable(ROUTE_PROFILE) {
                        ProfileScreen(
                            uiState = uiState,
                            onSetDarkMode = { mode -> viewModel.setDarkModeSetting(mode) },
                            onSetDailyGoal = { goal -> viewModel.setDailyGoalXp(goal) },
                            onPreviewVoice = { speaker ->
                                val sample = when (speaker) {
                                    Speaker.SARA -> "Hallo! Ich bin Sara, deine Deutschlehrerin. Lass uns zusammen lernen!"
                                    Speaker.ALI -> "Guten Morgen! Ich bin Ali und ich wohne jetzt in Berlin."
                                    Speaker.HERR_WEBER -> "Willkommen im Büro, Herr Ali. Schön, dass Sie pünktlich sind!"
                                }
                                ttsManager.speak(sample, speaker = speaker, slow = false)
                            }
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

        AnimatedVisibility(
            visible = showSplash,
            exit = fadeOut(tween(380))
        ) {
            SplashScreen(onFinished = { showSplash = false })
        }
    }
}
