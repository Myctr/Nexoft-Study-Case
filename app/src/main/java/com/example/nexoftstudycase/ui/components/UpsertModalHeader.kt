package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles

@Composable
fun UpsertModalHeader(title: String, cancel: () -> Unit, done: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.cancel),
            style = AppTextStyles.TitleLargeMedium.copy(
                color = AppColors.Blue.BluePrimary
            ),
            modifier = Modifier
                .clickable { cancel() }
        )
        Text(
            text = title,
            style = AppTextStyles.HeadlineSmallExtraBold,
        )
        Text(
            text = stringResource(R.string.done),
            style = AppTextStyles.TitleLargeBold.copy(
                color = AppColors.Blue.BluePrimary
            ),
            modifier = Modifier
                .clickable { done() }

        )
    }
}

@Preview(showBackground = true)
@Composable
private fun UpsertModalPreview() {
    UpsertModalHeader(
        title = "Upsert Modal",
        cancel = {},
        done = {})
}