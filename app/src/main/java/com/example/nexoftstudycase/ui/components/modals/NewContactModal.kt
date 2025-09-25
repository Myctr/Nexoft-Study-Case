package com.example.nexoftstudycase.ui.components.modals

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.components.inputs.InfoInput
import com.example.nexoftstudycase.ui.components.inputs.PhotoInput
import com.example.nexoftstudycase.ui.components.UpsertModalHeader

@Composable
fun NewContactModal(
    onBack: () -> Unit,
    onDone: (firstName: String, lastName: String, phoneNumber: String) -> Unit
) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }

    Column(
        Modifier
            .fillMaxHeight()
            .fillMaxWidth()
            .background(color = Color.White)
            .padding(horizontal = 16.dp, vertical = 30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        UpsertModalHeader(
            stringResource(R.string.new_contact),
            { onBack() },
            { onDone(firstName, lastName, phoneNumber) }
        )
        PhotoInput(
            Modifier.padding(top = 48.dp, bottom = 32.dp)
        )
        InfoInput(
            value = firstName, onValueChange = {
                firstName = it
            }, placeholder = stringResource(R.string.first_name),
            modifier = Modifier.padding(bottom = 12.dp)
        )
        InfoInput(
            value = lastName, onValueChange = {
                lastName = it
            }, placeholder = stringResource(R.string.last_name),
            modifier = Modifier.padding(bottom = 12.dp)
        )
        InfoInput(
            value = phoneNumber, onValueChange = {
                phoneNumber = it
            }, placeholder = stringResource(R.string.phone_number),
            modifier = Modifier.padding(bottom = 12.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NewContactModalPreview() {
    NewContactModal(onBack = {}, onDone = { firstName, lastName, phoneNumber -> })
}