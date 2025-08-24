package com.devsox.jetpackv1.ui.viewModel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.devsox.jetpackv1.Model.ResponseDTO
import kotlin.collections.emptyList

class CharactersViewModel : ViewModel() {
    private val _characters = mutableStateListOf<String>()
    val character: List<String> get() = _characters

    // Cargar personajes desde un DTO
    fun loadCharacters(): List<String> {
        return _characters
    }

    // Agregar un personaje
    fun addCharacter(character: String) {
        _characters.add(character)
    }

}