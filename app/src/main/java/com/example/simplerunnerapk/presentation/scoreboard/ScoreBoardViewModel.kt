package com.example.simplerunnerapk.presentation.scoreboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.simplerunnerapk.domain.model.ScoreModel
import com.example.simplerunnerapk.domain.usecase.GetScoresUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ScoreboardViewModel @Inject constructor(
    private val getScoresUseCase: GetScoresUseCase
) : ViewModel() {

    val scores: StateFlow<List<ScoreModel>> = getScoresUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )
}