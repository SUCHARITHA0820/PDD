package com.example.pdd.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor() : ViewModel() {

    // Genres
    val selectedGenres = mutableStateListOf<String>()

    // Mood
    private val _moodValue = MutableStateFlow(0.5f)
    val moodValue = _moodValue.asStateFlow()

    fun setMood(value: Float) {
        _moodValue.value = value
    }

    // Authors
    private val _authorQuery = MutableStateFlow("")
    val authorQuery = _authorQuery.asStateFlow()

    val selectedAuthors = mutableStateListOf<String>()

    private val allAuthors = listOf(
        "Haruki Murakami", "Stephen King", "J.K. Rowling", "George R.R. Martin",
        "Ernest Hemingway", "Virginia Woolf", "Gabriel García Márquez",
        "Fyodor Dostoevsky", "Jane Austen", "Agatha Christie", "Neil Gaiman",
        "Margaret Atwood", "Kazuo Ishiguro", "Donna Tartt", "Sally Rooney"
    )

    val authorSuggestions = _authorQuery
        .combine(MutableStateFlow(selectedAuthors)) { query, selected ->
            if (query.isBlank()) emptyList<String>()
            else allAuthors.filter { 
                it.contains(query, ignoreCase = true) && it !in selected 
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setAuthorQuery(value: String) {
        _authorQuery.value = value
    }

    fun addAuthor(author: String) {
        if (author !in selectedAuthors) {
            selectedAuthors.add(author)
        }
        _authorQuery.value = ""
    }

    fun removeAuthor(author: String) {
        selectedAuthors.remove(author)
    }

    // Reading Habits
    private val _selectedDailyTime = MutableStateFlow("30 min")
    val selectedDailyTime = _selectedDailyTime.asStateFlow()

    val selectedTimes = mutableStateListOf<String>("Evening")

    private val _selectedFormat = MutableStateFlow("Physical")
    val selectedFormat = _selectedFormat.asStateFlow()

    private val _selectedPace = MutableStateFlow("Balanced")
    val selectedPace = _selectedPace.asStateFlow()

    fun setDailyTime(value: String) {
        _selectedDailyTime.value = value
    }

    fun setFormat(value: String) {
        _selectedFormat.value = value
    }

    fun setPace(value: String) {
        _selectedPace.value = value
    }

    fun saveOnboarding() {
        // Logic to save all collected onboarding preferences
        // 1. Persist to DataStore
        // 2. Sync with Firestore
        // 3. Update AI recommendation model
    }
}
