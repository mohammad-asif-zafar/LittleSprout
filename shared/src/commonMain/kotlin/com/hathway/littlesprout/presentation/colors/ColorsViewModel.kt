package com.hathway.littlesprout.presentation.colors

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hathway.littlesprout.domain.model.AppSettings
import com.hathway.littlesprout.domain.model.ColorItem
import com.hathway.littlesprout.domain.repository.ProgressRepository
import com.hathway.littlesprout.domain.repository.SettingsRepository
import com.hathway.littlesprout.presentation.music.AudioPlayer
import com.hathway.littlesprout.presentation.music.getAudioPlayer
import com.hathway.littlesprout.presentation.util.CategoryConstants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import littlesprout.shared.generated.resources.*

class ColorsViewModel(
    private val progressRepository: ProgressRepository? = null,
    private val settingsRepository: SettingsRepository? = null,
    injectedAudioPlayer: AudioPlayer? = null
) : ViewModel() {
    private val audioPlayer = injectedAudioPlayer ?: getAudioPlayer()

    private val _colors = MutableStateFlow(
        listOf(
            ColorItem("Red", Res.drawable.img_color_red, 0xFFFF0000, "audio_red.mp3"),
            ColorItem("Blue", Res.drawable.img_color_blue, 0xFF0000FF, "audio_blue.mp3"),
            ColorItem("Green", Res.drawable.img_color_green, 0xFF008000, "audio_green.mp3"),
            ColorItem("Yellow", Res.drawable.img_color_yellow, 0xFFFFFF00, "audio_yellow.mp3"),
            ColorItem("Orange", Res.drawable.img_color_orange, 0xFFFFA500, "audio_orange.mp3"),
            ColorItem("Pink", Res.drawable.img_color_pink, 0xFFFFC0CB, "audio_pink.mp3"),
            ColorItem("Brown", Res.drawable.img_color_brown, 0xFFA52A2A, "audio_brown.mp3"),
            ColorItem("Black", Res.drawable.img_color_black, 0xFF000000, "audio_black.mp3"),
            ColorItem("Purple", Res.drawable.img_color_purple, 0xFF800080, "audio_purple.mp3"),
            ColorItem("White", Res.drawable.img_color_white, 0xFFFFFFFF, "audio_white.mp3"),
            ColorItem("Gray", Res.drawable.img_color_gray, 0xFF808080, "audio_gray.mp3"),
            ColorItem("Cyan", Res.drawable.img_color_cyan, 0xFF00FFFF, "audio_cyan.mp3"),
            ColorItem("Gold", Res.drawable.img_color_gold, 0xFFFFD700, "audio_gold.mp3")
        )
    )
    val colors = _colors.asStateFlow()

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex = _currentIndex.asStateFlow()

    private val _isCompleted = MutableStateFlow(false)
    val isCompleted = _isCompleted.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying = _isPlaying.asStateFlow()

    private val appSettings: StateFlow<AppSettings> = settingsRepository?.settings
        ?.stateIn(viewModelScope, SharingStarted.Eagerly, AppSettings())
        ?: MutableStateFlow(AppSettings())

    init {
        audioPlayer.preload(_colors.value.mapNotNull { it.soundRes })
        audioPlayer.onPlaybackComplete {
            _isPlaying.value = false
        }
    }

    fun playCurrentAudio(isAutoPlay: Boolean = false) {
        if (isAutoPlay && !appSettings.value.autoPlayEnabled) return
        if (!appSettings.value.soundEnabled) return
        if (appSettings.value.quietModeEnabled) return

        val current = _colors.value.getOrNull(_currentIndex.value)
        current?.soundRes?.let {
            _isPlaying.value = true
            audioPlayer.play(it, interruptCurrent = true)
            recordProgress(current.name, false)
        }
    }

    fun nextColor() {
        stopAudio()
        if (_currentIndex.value < _colors.value.size - 1) {
            _currentIndex.value++
            playCurrentAudio(isAutoPlay = true)
        } else {
            _isCompleted.value = true
            recordProgress("COLORS_COMPLETE", true)
        }
    }

    fun restart() {
        stopAudio()
        _isCompleted.value = false
        _currentIndex.value = 0
        playCurrentAudio()
    }

    fun clearCompletion() {
        stopAudio()
        _isCompleted.value = false
        _currentIndex.value = 0
    }

    fun previousColor() {
        stopAudio()
        if (_currentIndex.value > 0) {
            _currentIndex.value--
            playCurrentAudio(isAutoPlay = true)
        }
    }

    private fun recordProgress(activityId: String, completed: Boolean) {
        viewModelScope.launch {
            progressRepository?.recordActivity(activityId, CategoryConstants.COLORS, completed)
        }
    }

    private fun stopAudio() {
        audioPlayer.stop()
        _isPlaying.value = false
    }

    override fun onCleared() {
        super.onCleared()
        stopAudio()
    }
}
