package com.example.nexoftstudycase.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles
import kotlinx.coroutines.delay

@Composable
fun DoneScreen(
    onGoBack: () -> Unit
) {

    LaunchedEffect(Unit) {
        delay(5000)
        onGoBack()
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(color = Color.White)
            .clickable { onGoBack() },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.done),
            contentDescription = "No contacts available",
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Text(
            text = "All Done",
            style = AppTextStyles.HeadlineBold.copy(
                color = AppColors.Gray950
            ),
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = "New contact saved \uD83C\uDF89",
            style = AppTextStyles.TitleLargeMedium.copy(
                color = AppColors.Gray900
            )
        )
    }
}