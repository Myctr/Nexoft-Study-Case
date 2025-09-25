package com.example.nexoftstudycase.utils

import androidx.navigation.NavHostController

fun NavHostController.navigateToContacts () {
    navigate(CONTACTS_ROUTE)
}
fun NavHostController.navigateToDone () {
    navigate(DONE_ROUTE)
}