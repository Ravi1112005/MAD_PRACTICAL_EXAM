package com.example.mad_practical_exam.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Web
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mad_practical_exam.components.GradientButton
import com.example.mad_practical_exam.navigation.Screen
import com.example.mad_practical_exam.ui.theme.NavyBlue
import com.example.mad_practical_exam.utils.openUrl
import kotlinx.coroutines.launch

@Composable
fun MainScreen(navController: NavController) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Open a Website",
                        style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
                        color = NavyBlue
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GradientButton(
                        text = "Ganpat University",
                        onClick = { openUrl(context, "https://www.ganpatuniversity.ac.in/") },
                        icon = Icons.Filled.Web
                    )
                }
            }

            Card(elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Show Animation",
                        style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
                        color = NavyBlue
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GradientButton(
                        text = "Show Animation",
                        onClick = { navController.navigate(Screen.Animation.route) },
                        icon = Icons.Filled.PlayArrow
                    )
                }
            }

            Card(elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Show a Snackbar",
                        style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
                        color = NavyBlue
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    GradientButton(
                        text = "Show Snackbar",
                        onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar("Hello How are you?")
                            }
                        },
                        icon = Icons.Filled.Info
                    )
                }
            }
        }
    }
}
