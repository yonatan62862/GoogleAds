package com.mobile.kidozadtask.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import java.time.LocalTime
import java.time.format.DateTimeFormatter

class AdViewModel : ViewModel() {
    private val _logs = mutableStateListOf<String>()
    val logs: List<String> = _logs

    fun log(message: String) {
        _logs.add(0, "${getCurrentTime()} - $message")
    }

    private fun getCurrentTime(): String {
        val formatter = DateTimeFormatter.ofPattern("HH:mm:ss")
        return LocalTime.now().format(formatter)
    }
}
