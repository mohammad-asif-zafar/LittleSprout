package com.hathway.littlesprout.presentation.animals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hathway.littlesprout.domain.model.AnimalItem
import com.hathway.littlesprout.domain.repository.ProgressRepository
import com.hathway.littlesprout.presentation.music.AudioPlayer
import com.hathway.littlesprout.presentation.music.getAudioPlayer
import com.hathway.littlesprout.presentation.util.CategoryConstants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import littlesprout.shared.generated.resources.*

class AnimalsViewModel(
    private val progressRepository: ProgressRepository? = null,
    injectedAudioPlayer: AudioPlayer? = null
) : ViewModel() {
    private val audioPlayer = injectedAudioPlayer ?: getAudioPlayer()

    /*private val _animals = MutableStateFlow(
        listOf(
            AnimalItem(name = "Lion", image = Res.drawable.img_lion, audio = "audio_lion.mp3"),
            AnimalItem(name = "Tiger", image = Res.drawable.img_tiger, audio = "audio_tiger.mp3"),
            AnimalItem(name = "Elephant", image = Res.drawable.img_elephant, audio = "audio_elephant.mp3"),
            AnimalItem(name = "Giraffe", image = Res.drawable.img_giraffe, audio = "audio_giraffe.mp3"),
            AnimalItem(name = "Monkey", image = Res.drawable.img_monkey, audio = "audio_monkey.mp3"),
            AnimalItem(name = "Panda", image = Res.drawable.img_panda, audio = "audio_panda.mp3"),
            AnimalItem(name = "Zebra", image = Res.drawable.img_zebra, audio = "audio_zebra.mp3"),
            AnimalItem(name = "Cat", image = Res.drawable.img_cat, audio = "audio_cat.mp3")
        )
    )*/

    private val _animals = MutableStateFlow(
        listOf(
            AnimalItem(name = "Lion", image = Res.drawable.img_lion, audio = "audio_lion.mp3"),
            AnimalItem(name = "Tiger", image = Res.drawable.img_tiger, audio = "audio_tiger.mp3"),
            AnimalItem(name = "Elephant", image = Res.drawable.img_elephant, audio = "audio_elephant.mp3"),
            AnimalItem(name = "Giraffe", image = Res.drawable.img_giraffe, audio = "audio_giraffe.mp3"),
            AnimalItem(name = "Monkey", image = Res.drawable.img_monkey, audio = "audio_monkey.mp3"),
            AnimalItem(name = "Panda", image = Res.drawable.img_panda, audio = "audio_panda.mp3"),
            AnimalItem(name = "Zebra", image = Res.drawable.img_zebra, audio = "audio_zebra.mp3"),
            AnimalItem(name = "Cat", image = Res.drawable.img_cat, audio = "audio_cat.mp3"),
            AnimalItem(name = "Dog", image = Res.drawable.img_dog, audio = "audio_dog.mp3"),
            AnimalItem(name = "Bear", image = Res.drawable.icon_bear, audio = "audio_bear.mp3"),
            AnimalItem(name = "Rabbit", image = Res.drawable.icon_rabbit, audio = "audio_rabbit.mp3"),
            AnimalItem(name = "Fox", image = Res.drawable.icon_fox, audio = "audio_fox.mp3"),
            AnimalItem(name = "Wolf", image = Res.drawable.icon_wolf, audio = "audio_wolf.mp3"),
            AnimalItem(name = "Deer", image = Res.drawable.icon_deer, audio = "audio_deer.mp3"),
            AnimalItem(name = "Horse", image = Res.drawable.icon_horse, audio = "audio_horse.mp3"),
            AnimalItem(name = "Cow", image = Res.drawable.icon_cow, audio = "audio_cow.mp3"),
            AnimalItem(name = "Sheep", image = Res.drawable.icon_sheep, audio = "audio_sheep.mp3"),
            AnimalItem(name = "Goat", image = Res.drawable.icon_goat, audio = "audio_goat.mp3"),
            AnimalItem(name = "Pig", image = Res.drawable.icon_pig, audio = "audio_pig.mp3"),
            AnimalItem(name = "Donkey", image = Res.drawable.icon_donkey, audio = "audio_donkey.mp3"),
            AnimalItem(name = "Kangaroo", image = Res.drawable.icon_kangaroo, audio = "audio_kangaroo.mp3"),
            AnimalItem(name = "Koala", image = Res.drawable.icon_koala, audio = "audio_koala.mp3"),
            AnimalItem(name = "Hippopotamus", image = Res.drawable.icon_hippopotamus, audio = "audio_hippopotamus.mp3"),
            AnimalItem(name = "Rhinoceros", image = Res.drawable.icon_rhinoceros, audio = "audio_rhinoceros.mp3"),
            AnimalItem(name = "Cheetah", image = Res.drawable.icon_cheetah, audio = "audio_cheetah.mp3"),
            AnimalItem(name = "Leopard", image = Res.drawable.icon_leopard, audio = "audio_leopard.mp3"),
            AnimalItem(name = "Gorilla", image = Res.drawable.icon_gorilla, audio = "audio_gorilla.mp3"),
            AnimalItem(name = "Camel", image = Res.drawable.icon_camel, audio = "audio_camel.mp3"),
            AnimalItem(name = "Squirrel", image = Res.drawable.icon_squirrel, audio = "audio_squirrel.mp3"),
            AnimalItem(name = "Hedgehog", image = Res.drawable.icon_hedgehog, audio = "audio_hedgehog.mp3"),
            AnimalItem(name = "Raccoon", image = Res.drawable.icon_raccoon, audio = "audio_raccoon.mp3"),
            AnimalItem(name = "Otter", image = Res.drawable.icon_otter, audio = "audio_otter.mp3"),
            AnimalItem(name = "Mouse", image = Res.drawable.icon_mouse, audio = "audio_mouse.mp3"),
            AnimalItem(name = "Crocodile", image = Res.drawable.icon_crocodile, audio = "audio_crocodile.mp3"),
            AnimalItem(name = "Turtle", image = Res.drawable.icon_turtle, audio = "audio_turtle.mp3"),
            AnimalItem(name = "Frog", image = Res.drawable.icon_frog, audio = "audio_frog.mp3"),
            AnimalItem(name = "Snake", image = Res.drawable.icon_snake, audio = "audio_snake.mp3"),
            AnimalItem(name = "Dolphin", image = Res.drawable.icon_dolphin, audio = "audio_dolphin.mp3"),
            AnimalItem(name = "Whale", image = Res.drawable.icon_whale, audio = "audio_whale.mp3"),
            AnimalItem(name = "Shark", image = Res.drawable.icon_shark, audio = "audio_shark.mp3"),
            AnimalItem(name = "Octopus", image = Res.drawable.icon_octopus, audio = "audio_octopus.mp3"),
            AnimalItem(name = "Seal", image = Res.drawable.icon_seal, audio = "audio_seal.mp3")
        )
    )

    val animals = _animals.asStateFlow()

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex = _currentIndex.asStateFlow()

    private val _isCompleted = MutableStateFlow(false)
    val isCompleted = _isCompleted.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying = _isPlaying.asStateFlow()

    init {
        // Preload animal sounds
        audioPlayer.preload(_animals.value.mapNotNull { it.audio })
        audioPlayer.onPlaybackComplete {
            _isPlaying.value = false
        }
        // Play the first animal sound on launch
        playAnimalSound()
    }

    fun nextAnimal() {
        stopAudio()
        if (_currentIndex.value < _animals.value.size - 1) {
            _currentIndex.value++
            playAnimalSound()
        } else {
            _isCompleted.value = true
            recordProgress("ANIMALS_COMPLETE", true)
        }
    }

    fun restart() {
        stopAudio()
        _isCompleted.value = false
        _currentIndex.value = 0
        playAnimalSound()
    }

    fun clearCompletion() {
        stopAudio()
        _isCompleted.value = false
        _currentIndex.value = 0
    }

    fun previousAnimal() {
        stopAudio()
        if (_currentIndex.value > 0) {
            _currentIndex.value--
            playAnimalSound()
        }
    }

    fun playAnimalSound() {
        val currentAnimal = _animals.value.getOrNull(_currentIndex.value)
        currentAnimal?.audio?.let { audioFile ->
            _isPlaying.value = true
            audioPlayer.play(audioFile, interruptCurrent = true)
            recordProgress(currentAnimal.name, false)
        }
    }

    private fun recordProgress(activityId: String, completed: Boolean) {
        viewModelScope.launch {
            progressRepository?.recordActivity(activityId, CategoryConstants.ANIMALS, completed)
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
