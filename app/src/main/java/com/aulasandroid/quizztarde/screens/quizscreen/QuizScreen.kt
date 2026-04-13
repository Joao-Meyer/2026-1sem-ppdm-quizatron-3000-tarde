package com.aulasandroid.quizztarde.screens.quizscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.aulasandroid.quizztarde.components.AlternativaQuestao

@Composable
fun QuizScreen(
    modifier: Modifier = Modifier,
    quizScreenViewModel: QuizScreenViewModel
) {
    val acertos by quizScreenViewModel.acertos.observeAsState(initial = 0)

    val alternativaSelecionada by quizScreenViewModel
        .alternativaSelecionada.observeAsState(initial = "")

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        CardQuestao(
            enunciado = "Qual a capital da França",
            alternativas = listOf(
                "Londres",
                "Paris",
                "Itapevi",
                "Berlim"
            ),
            alternativaCorreta = "Paris",
            alternativaSelecionada = alternativaSelecionada,
            respondeuQuestao = {
                quizScreenViewModel.alterarAlternativaSelecionada(
                    alternativa = it
                )

                quizScreenViewModel.incrementaPontuacao(alternativaCorreta = "Paris")
            }
        )

        Text("$acertos")
    }
}

@Composable
fun CardQuestao(
    enunciado: String,
    alternativas: List<String>,
    alternativaSelecionada: String,
    alternativaCorreta: String,
    respondeuQuestao: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = enunciado
            )

            alternativas.forEach {
                AlternativaQuestao(
                    textoAlternativa = it,
                    alternativaSelecionada = alternativaSelecionada,
                    alternativaCorreta = alternativaCorreta == it,
                    selecionarAlternativa = {
                        respondeuQuestao(it)
                    }
                )
            }
        }
    }
}
