package com.example.kmm.shared.presentation

import com.example.kmm.shared.model.Note

data class NotesUiState(
    val notes: List<Note> = emptyList(),
    val draftTitle: String = ""
)
