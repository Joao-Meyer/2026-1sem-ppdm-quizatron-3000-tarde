package com.aulasandroid.quizztarde.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun AlternativaQuestao(
    textoAlternativa: String,
    alternativaSelecionada: String,
    alternativaCorreta: Boolean,
    selecionarAlternativa: () -> Unit
) {
    var corAlternativa = if (alternativaSelecionada == "") {
        ButtonDefaults.outlinedButtonColors().containerColor
    } else {
        if (alternativaCorreta) {
            Color.Green
        } else {
            Color.Red
        }
    }

    OutlinedButton(
        modifier = Modifier.fillMaxWidth(),
        onClick = selecionarAlternativa,
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = corAlternativa
        )
    ) {
        Text(
            text = textoAlternativa,
            color = Color.Black
        )
    }
}