package com.aulasandroid.quizztarde.screens.quizscreen

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class QuizScreenViewModel : ViewModel() {
    private val _acertos = MutableLiveData<Int>(0)
    val acertos: LiveData<Int> = _acertos

    private val _alternativaSelecionada = MutableLiveData<String>("")
    val alternativaSelecionada: LiveData<String> = _alternativaSelecionada

    fun incrementaPontuacao(alternativaCorreta: String) {

        if (_alternativaSelecionada.value == alternativaCorreta) {
            _acertos.value = _acertos.value!! + 1
        }
    }

    fun alterarAlternativaSelecionada(alternativa: String) {
        _alternativaSelecionada.value = alternativa
    }
}