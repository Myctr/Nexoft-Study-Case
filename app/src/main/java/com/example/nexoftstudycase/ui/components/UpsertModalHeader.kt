package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles


@Composable
fun UpsertModalHeader (title:String,cancel: () -> Unit,done: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween) {
        Text(
            text = "Cancel",
            style = AppTextStyles.TitleLargeMedium.copy(
                color = AppColors.BluePrimary
            ),
            modifier = Modifier
                .clickable { cancel() }
            )
        Text(
            text = title,
            style = AppTextStyles.HeadlineSmallExtraBold,
        )
        Text(
            text = "Done",
            style = AppTextStyles.TitleLargeBold.copy(
                color = AppColors.BluePrimary
            ),
            modifier = Modifier
                .clickable { done() }

            )
    }
}