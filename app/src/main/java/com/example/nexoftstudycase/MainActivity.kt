package com.example.nexoftstudycase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nexoftstudycase.ui.screens.ContactsScreen
import com.example.nexoftstudycase.ui.screens.DoneScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            NavHost(
                navController = navController,
                startDestination = "contacts"
            ) {
                composable("contacts") {
                    ContactsScreen(
                        onDone = { navController.navigate("done") }
                    )
                }
                composable("done") {
                    DoneScreen(onGoBack = { navController.popBackStack() })
                }
            }
        }
    }
}


