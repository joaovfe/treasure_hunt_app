package com.main.treasurehunt.repository

import com.main.treasurehunt.model.Clue

class ClueRepository {

    fun getClues(): List<Clue> {
        return listOf(
            Clue(0, "Qual é o animal que mia?", "gato"),
            Clue(1, "Qual é a capital da França?", "paris"),
            Clue(2, "Quanto é 2 + 2?", "4")
        )
    }
}