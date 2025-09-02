package com.main.treasurehunt.ui.screen.clue

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.treasurehunt.ui.screen.clue.ClueViewModel
import com.main.treasurehunt.ui.components.ClueTextField
import com.main.treasurehunt.ui.navigation.Routes

@Composable
fun ClueScreen(navController: NavController, clueId: Int, viewModel: ClueViewModel = viewModel()) {
    val clue = viewModel.getClueById(clueId)
    val currentAnswer by viewModel.currentAnswer
    val isCorrect by viewModel.isCorrect

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = clue.question, style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        ClueTextField(
            value = currentAnswer,
            onValueChange = { viewModel.currentAnswer.value = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { viewModel.checkAnswer(clueId) }) {
            Text("Verificar resposta")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Voltar")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    if (clueId + 1 < viewModel.totalClues()) {
                        navController.navigate("${Routes.CLUE}/${clueId + 1}")
                    } else {
                        navController.navigate(Routes.TREASURE)
                    }
                },
                enabled = isCorrect,
                modifier = Modifier.weight(1f)
            ) {
                Text("Próxima Pista")
            }
        }
    }
}
