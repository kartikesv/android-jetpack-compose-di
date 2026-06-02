package com.mine.jetpackcomposedi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mine.jetpackcomposedi.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(): ViewModel(){

    private val _listData = MutableStateFlow<UiState>(UiState.Loading)
    val listData = _listData.asStateFlow()

    fun getProgrammingLanguages(): MutableStateFlow<UiState> {
        viewModelScope.launch {
            delay(2000)
            try {
                val list = mutableListOf("Java", "Kotlin", "Python", "Ruby", "Cafka")
                _listData.value = UiState.Success(list)
            } catch (e: Exception) {
                _listData.value = UiState.Error("error while loading data")
            }
        }
        return _listData
    }
}