package com.example.nexoftstudycase.ui.modals

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.ui.components.InfoInput
import com.example.nexoftstudycase.ui.components.PhotoInput
import com.example.nexoftstudycase.ui.components.UpsertModalHeader

@Composable
fun NewContactModal (onBack: () -> Unit, onDone: (firstName:String,lastName:String,phoneNumber:String) -> Unit) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }


    Column(
        Modifier.fillMaxHeight().fillMaxWidth().background(color = Color.White)
            .padding(horizontal = 16.dp, vertical = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,


    ) {
        UpsertModalHeader(
            "New Contact",
            { onBack() },
            { onDone(firstName,lastName,phoneNumber) }
        )
        PhotoInput(
            Modifier.padding(top = 48.dp, bottom = 32.dp)
        )
        InfoInput(value = firstName, onValueChange = {
            firstName = it
        }, placeholder = "First Name",
            modifier = Modifier.padding(bottom = 12.dp))
        InfoInput(value = lastName, onValueChange = {
            lastName = it
        }, placeholder = "Last Name",
            modifier = Modifier.padding(bottom = 12.dp))
        InfoInput(value = phoneNumber, onValueChange = {
            phoneNumber = it
        }, placeholder = "Phone Number",
            modifier = Modifier.padding(bottom = 12.dp))
    }
}