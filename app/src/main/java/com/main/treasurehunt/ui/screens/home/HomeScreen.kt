package com.main.treasurehunt.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.main.treasurehunt.ui.navigation.Routes

@Composable
fun HomeScreen(navController: NavController) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Button(
                onClick = { navController.navigate("${Routes.CLUE}/0") },
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Iniciar caça ao tesouro")
            }
        }
    }
}
