package com.example.kmm.shared.data

import com.example.kmm.shared.model.Note
import kotlinx.coroutines.flow.Flow

interface NoteRepository {
    fun observeNotes(): Flow<List<Note>>
    suspend fun addNote(title: String)
}
