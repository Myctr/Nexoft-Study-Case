package com.example.nexoftstudycase.ui.components.modals

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.common.model.User
import com.example.nexoftstudycase.ui.components.ContactDetailHeader
import com.example.nexoftstudycase.ui.components.inputs.InfoInput
import com.example.nexoftstudycase.ui.components.inputs.PhotoInput

@Composable
fun ContactDetailModal(
    user: User?,
    editContactOnPress: () -> Unit,
    deleteContactOnPress: () -> Unit
) {
    if (user != null) {
        Column(
            Modifier
                .fillMaxHeight()
                .fillMaxWidth()
                .background(color = Color.White)
                .padding(horizontal = 16.dp, vertical = 30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactDetailHeader(
                editContactOnPress,
                deleteContactOnPress
            )
            PhotoInput(
                Modifier.padding(top = 48.dp,
                    bottom = 32.dp)
            )
            InfoInput(
                value = user.firstName,
                placeholder = stringResource(R.string.first_name),
                enabled = false,
                modifier = Modifier
                    .padding(bottom = 12.dp)
            )
            InfoInput(
                value = user.lastName,
                placeholder = stringResource(R.string.last_name),
                enabled = false,
                modifier = Modifier
                    .padding(bottom = 12.dp)
            )
            InfoInput(
                value = user.phoneNumber,
                placeholder = stringResource(R.string.phone_number),
                enabled = false,
                modifier = Modifier
                    .padding(bottom = 12.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchInputPreview() {
    val user = User(
        id = null,
        firstName = "Lorem",
        lastName = "Ipsum",
        phoneNumber = "+905425555555",
        profileImageUrl = ""
    )
    ContactDetailModal(user = user,
        editContactOnPress = {},
        deleteContactOnPress = {})
}