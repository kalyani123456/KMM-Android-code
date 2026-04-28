package com.example.kmm.shared.presentation

import com.example.kmm.shared.data.NoteRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NotesViewModel(
    private val repository: NoteRepository
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    init {
        scope.launch {
            repository.observeNotes().collect { notes ->
                _uiState.update { state ->
                    state.copy(notes = notes)
                }
            }
        }
    }

    fun onTitleChange(value: String) {
        _uiState.update { it.copy(draftTitle = value) }
    }

    fun saveNote() {
        val title = _uiState.value.draftTitle
        scope.launch {
            repository.addNote(title)
            _uiState.update { it.copy(draftTitle = "") }
        }
    }

    fun observeUiState(observer: (NotesUiState) -> Unit): CloseableHandle {
        observer(_uiState.value)

        val job: Job = scope.launch {
            uiState.collectLatest { state ->
                observer(state)
            }
        }

        return CloseableHandle(job::cancel)
    }

    fun clear() {
        scope.cancel()
    }
}
