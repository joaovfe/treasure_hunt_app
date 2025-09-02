package com.example.treasurehunt.ui.screen.clue

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.main.treasurehunt.repository.ClueRepository

class ClueViewModel : ViewModel() {

    private val repository = ClueRepository()
    private val clues = repository.getClues()

    var currentAnswer = mutableStateOf("")
    var isCorrect = mutableStateOf(false)

    fun getClueById(id: Int) = clues[id]

    fun checkAnswer(id: Int) {
        val clue = clues[id]
        isCorrect.value = currentAnswer.value.trim().equals(clue.answer, ignoreCase = true)
    }

    fun totalClues() = clues.size
}
