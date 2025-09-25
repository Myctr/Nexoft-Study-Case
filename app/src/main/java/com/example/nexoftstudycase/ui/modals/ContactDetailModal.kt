package com.example.nexoftstudycase.ui.modals

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.data.model.User
import com.example.nexoftstudycase.ui.components.ContactDetailHeader
import com.example.nexoftstudycase.ui.components.InfoInput
import com.example.nexoftstudycase.ui.components.PhotoInput

@Composable
fun ContactDetailModal(user: User?,editContactOnPress: () -> Unit, deleteContactOnPress: () -> Unit) {

    if (user !== null) {
        Column(
            Modifier
                .fillMaxHeight()
                .fillMaxWidth()
                .background(color = Color.White)
                .padding(horizontal = 16.dp, vertical = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactDetailHeader(
                editContactOnPress
                ,deleteContactOnPress
            )
            PhotoInput(
                Modifier.padding(top = 48.dp, bottom = 32.dp)
            )
            InfoInput(
                value = user.firstName, placeholder = "First Name", enabled = false,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            InfoInput(
                value = user.lastName, placeholder = "Last Name", enabled = false,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            InfoInput(
                value = user.phoneNumber, placeholder = "Phone Number", enabled = false,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }


    }
}