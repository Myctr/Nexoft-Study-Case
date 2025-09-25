package com.example.nexoftstudycase.ui.modals


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles

@Composable
fun DeleteConfirmationModal(onNoClick: () -> Unit, onYesClick: () -> Unit) {
    Column(
        modifier = Modifier

            .fillMaxSize()
            .background(color = Color.White)
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Text(
            text = "Delete Contact",
            style = AppTextStyles.HeadlineSmallBold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Are you sure you want to delete this contact?",
            style = AppTextStyles.TitleMediumMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        Row {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color.White)
                    .border(1.dp, AppColors.Gray950, RoundedCornerShape(28.dp))
                    .clickable() { onNoClick() }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("No", style = AppTextStyles.TitleLargeSemiBold.copy(color = AppColors.Gray950))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(28.dp))
                    .background(AppColors.Gray950)
                    .border(1.dp, AppColors.Gray950, RoundedCornerShape(28.dp))
                    .clickable() { onYesClick() }
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Yes", style = AppTextStyles.TitleLargeSemiBold.copy(color = Color.White))
            }
        }
    }
}