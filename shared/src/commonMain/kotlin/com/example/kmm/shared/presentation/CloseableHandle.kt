package com.example.kmm.shared.presentation

class CloseableHandle(
    private val onClose: () -> Unit
) {
    fun close() {
        onClose()
    }
}
