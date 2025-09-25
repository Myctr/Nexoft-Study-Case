package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles

@Composable
fun NoResults () {
    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp)
            .padding(top = 48.dp)
            ,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(
            painter = painterResource(id = R.drawable.noresult),
            contentDescription = "No contacts available",
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Text(
            text = "No Results",
            style = AppTextStyles.HeadlineBold.copy(
                color = AppColors.Gray950
            ),
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "The user you are looking for could not be found.",
            style = AppTextStyles.TitleLargeMedium.copy(
                color = AppColors.Gray900
            )
        )
    }
}