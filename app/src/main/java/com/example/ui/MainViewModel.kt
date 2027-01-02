package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.ProgressRepository
import com.example.data.local.ReviewItemEntity
import com.example.data.local.SectionKind
import com.example.data.local.UnitProgressEntity
import com.example.data.local.UserStatsEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MainUiState(
    val userStats: UserStatsEntity = UserStatsEntity(),
    val unitProgress: Map<String, UnitProgressEntity> = emptyMap(),
    val reviewItems: List<ReviewItemEntity> = emptyList(),
    val isReady: Boolean = false
) {
    val dueReviewItems: List<ReviewItemEntity>
        get() {
            val now = System.currentTimeMillis()
            return reviewItems.filter { it.nextReviewAt <= now }
        }
}

class MainViewModel(
    private val repository: ProgressRepository
) : ViewModel() {

    private val _lastBannerMessage = MutableStateFlow<String?>(null)
    val lastBannerMessage: StateFlow<String?> = _lastBannerMessage.asStateFlow()

    val uiState: StateFlow<MainUiState> = combine(
        repository.userStats,
        repository.allUnitProgress,
        repository.allReviewItems
    ) { stats, progress, reviews ->
        MainUiState(
            userStats = stats,
            unitProgress = progress,
            reviewItems = reviews,
            isReady = true
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun markLearnCompleted(unitId: String) {
        viewModelScope.launch {
            repository.markLearnCompleted(unitId, xpReward = 25)
        }
    }

    fun markPracticeCompleted(unitId: String) {
        viewModelScope.launch {
            repository.markPracticeCompleted(unitId, xpReward = 35)
        }
    }

    fun markSectionCompleted(unitId: String, section: SectionKind, xpReward: Int = 20) {
        viewModelScope.launch {
            repository.markSectionCompleted(unitId, section, xpReward)
        }
    }

    fun recordWrongAnswer(
        itemKey: String,
        unitId: String,
        category: String,
        prompt: String,
        hintRomanUrdu: String,
        correctAnswer: String,
        userAnswer: String,
        explanationRomanUrdu: String
    ) {
        viewModelScope.launch {
            repository.recordWrongAnswer(
                itemKey = itemKey,
                unitId = unitId,
                category = category,
                prompt = prompt,
                hintRomanUrdu = hintRomanUrdu,
                correctAnswer = correctAnswer,
                userAnswer = userAnswer,
                explanationRomanUrdu = explanationRomanUrdu
            )
        }
    }

    fun recordChapterTestOutcome(
        unitId: String,
        scorePercent: Int,
        weakTags: List<String>,
        onResult: (unlockedNext: Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val unlocked = repository.recordChapterTestOutcome(unitId, scorePercent, weakTags)
            if (unlocked) {
                _lastBannerMessage.value = "Nice work! You scored 70%+ and unlocked the next chapter!"
            }
            onResult(unlocked)
        }
    }

    fun awardBonusXp(amount: Int, message: String? = null) {
        viewModelScope.launch {
            repository.awardBonusXp(amount)
            if (message != null) {
                _lastBannerMessage.value = message
            }
        }
    }

    fun recordUnitTestResult(
        unitId: String,
        scorePercent: Int,
        onResult: (unlockedNext: Boolean) -> Unit
    ) {
        recordChapterTestOutcome(unitId, scorePercent, emptyList(), onResult)
    }

    fun gradeReviewItem(itemKey: String, remembered: Boolean) {
        viewModelScope.launch {
            repository.gradeReviewItem(itemKey, remembered)
        }
    }

    fun setDarkModeSetting(mode: String) {
        viewModelScope.launch {
            repository.setDarkModeSetting(mode)
        }
    }

    fun setDailyGoalXp(goal: Int) {
        viewModelScope.launch {
            repository.setDailyGoalXp(goal)
        }
    }

    fun protectStreakWithFreeze(message: String) {
        viewModelScope.launch {
            repository.protectStreakWithFreeze()
            _lastBannerMessage.value = message
        }
    }

    fun showBannerMessage(message: String) {
        _lastBannerMessage.value = message
    }

    fun clearBannerMessage() {
        _lastBannerMessage.value = null
    }
}

class MainViewModelFactory(
    private val repository: ProgressRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
