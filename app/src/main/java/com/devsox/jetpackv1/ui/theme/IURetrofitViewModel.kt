package com.devsox.jetpackv1.ui.theme

import androidx.compose.runtime.State
import com.devsox.jetpackv1.Model.ResponseDTO

interface IURetrofitViewModel {
    val character: State<ResponseDTO>
    fun loaderCharacter()
}