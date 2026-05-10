package com.example.a221486_cikguizwan_project1

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FitViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(UserProfile())
    val uiState: StateFlow<UserProfile> = _uiState.asStateFlow()

    private val _goalsList = MutableStateFlow<List<Goal>>(emptyList())
    val goalsList: StateFlow<List<Goal>> = _goalsList.asStateFlow()


    fun updateProfile(newName: String, newAge: String, newWeight: String, newGender: String) {
        _uiState.update {
            it.copy(
                name = if (newName.isBlank()) it.name else newName,
                age = newAge,
                weight = newWeight,
                gender = newGender
            )
        }
    }

    // Fungsi tambah matlamat baru (Tambah untuk Project 1)
    fun addGoal(title: String, description: String) {
        val newGoal = Goal(title, description)
        _goalsList.update { currentList ->
            currentList + newGoal
        }
    }
}