# KMM ViewModel and Database Pattern

In Kotlin Multiplatform, the clean pattern is:

`UI -> ViewModel/state holder -> Repository -> Database`

## What lives where

- `commonMain`
  - UI state classes
  - ViewModel/state holder logic
  - repository interfaces
  - business rules
- `androidMain`
  - Android-only implementations if needed
- `iosMain`
  - iOS-only implementations if needed

## Important rule

The shared ViewModel should not talk directly to SQL or platform database APIs.
It should call a repository interface such as `NoteRepository`.

That lets you:

- use the same logic on Android and iOS
- swap in a real database implementation later
- keep UI code simple

## In this project

Example files:

- `shared/.../presentation/NotesViewModel.kt`
- `shared/.../presentation/NotesUiState.kt`
- `shared/.../data/NoteRepository.kt`
- `shared/.../data/InMemoryNoteRepository.kt`

`InMemoryNoteRepository` is only a teaching/demo repository. In a real app, replace it with a real database-backed repository.

## Real database choices for KMM

Good KMM database options:

- SQLDelight
- Room with KMP support if your stack requires it

Typical real flow:

1. Create local tables
2. Write a repository implementation that queries/inserts
3. Expose `Flow<List<...>>` from repository
4. Collect that flow in the shared ViewModel
5. Android Compose and iOS SwiftUI observe the state

## Android usage

Android Compose can collect `uiState` and render it.

## iOS usage

The iOS app calls the shared ViewModel and observes exported state through your iOS bridge layer.

## Practical takeaway

In KMM, treat the shared "ViewModel" as a shared state holder.
Put database access behind a repository so both Android and iOS use the same logic.
