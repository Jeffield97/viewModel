package com.devsox.jetpackv1.ui.theme

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsox.jetpackv1.Model.ResponseDTO
import com.devsox.jetpackv1.Repository.RetrofitRepository
import kotlinx.coroutines.launch

class RetrofitViewModel() : ViewModel(), IURetrofitViewModel {
    val _character = mutableStateOf<ResponseDTO?>(null)
    override val character: State<ResponseDTO>
        get() = _character as State<ResponseDTO>
    private val repository = RetrofitRepository()

    override fun loaderCharacter() {
        viewModelScope.launch {
            val response = repository.getCharacters()
            _character.value = response
        }
    }

}