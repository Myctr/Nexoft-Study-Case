package com.example.nexoftstudycase.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nexoftstudycase.ui.screens.contacts.ContactsScreen
import com.example.nexoftstudycase.ui.screens.done.DoneScreen
import com.example.nexoftstudycase.utils.CONTACTS_ROUTE
import com.example.nexoftstudycase.utils.DONE_ROUTE
import com.example.nexoftstudycase.utils.navigateToDone

@Composable
fun RootHost(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = CONTACTS_ROUTE
    ) {
        composable(CONTACTS_ROUTE) {
            ContactsScreen(
                onDone = { navController.navigateToDone() }
            )
        }
        composable(DONE_ROUTE) {
            DoneScreen(onGoBack = { navController.popBackStack() })
        }
    }
}

