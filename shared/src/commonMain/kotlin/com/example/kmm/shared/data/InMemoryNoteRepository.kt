package com.example.kmm.shared.data

import com.example.kmm.shared.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InMemoryNoteRepository : NoteRepository {
    private val notes = MutableStateFlow(
        listOf(
            Note(id = 1, title = "Learn KMM shared module"),
            Note(id = 2, title = "Connect repository to real database")
        )
    )

    override fun observeNotes(): Flow<List<Note>> = notes.asStateFlow()

    override suspend fun addNote(title: String) {
        val trimmedTitle = title.trim()
        if (trimmedTitle.isEmpty()) return

        notes.update { current ->
            val nextId = (current.maxOfOrNull { it.id } ?: 0) + 1
            current + Note(id = nextId, title = trimmedTitle)
        }
    }
}
