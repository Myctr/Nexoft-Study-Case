package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.Image

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles

@Composable
fun NoContacts(createNewContact: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "No contacts available",
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "No Contacts",
                style = AppTextStyles.HeadlineBold,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Text(
                text = "Contacts you’ve added will appear here.",
                style = AppTextStyles.TitleLargeMedium.copy(
                    color = AppColors.Gray900
                )
            )
            Text(
                text = "Create New Contact",
                style = AppTextStyles.TitleLargeBold.copy(
                    color = AppColors.BluePrimary
                ),
                modifier = Modifier
                    .clickable { createNewContact() }
                    .padding(vertical = 16.dp),

            )
        }
    }
}


