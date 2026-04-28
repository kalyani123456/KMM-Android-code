package com.example.kmm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kmm.shared.data.InMemoryNoteRepository
import com.example.kmm.shared.presentation.NotesUiState
import com.example.kmm.shared.presentation.NotesViewModel
import com.example.kmm.ui.theme.KMMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel = remember {
                NotesViewModel(InMemoryNoteRepository())
            }
            val uiState by viewModel.uiState.collectAsState()

            DisposableEffect(viewModel) {
                onDispose {
                    viewModel.clear()
                }
            }

            KMMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NotesScreen(
                        uiState = uiState,
                        onTitleChange = viewModel::onTitleChange,
                        onSaveClick = viewModel::saveNote,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun NotesScreen(
    uiState: NotesUiState,
    onTitleChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "KMM ViewModel + Repository example")
        OutlinedTextField(
            value = uiState.draftTitle,
            onValueChange = onTitleChange,
            label = { Text("Enter note title") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = onSaveClick) {
            Text("Save note")
        }
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.notes, key = { it.id }) { note ->
                Text(text = "${note.id}. ${note.title}")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NotesScreenPreview() {
    KMMTheme {
        NotesScreen(
            uiState = NotesUiState(
                notes = listOf(),
                draftTitle = "Preview note"
            ),
            onTitleChange = {},
            onSaveClick = {}
        )
    }
}
