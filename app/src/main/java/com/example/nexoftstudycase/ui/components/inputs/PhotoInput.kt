package com.example.nexoftstudycase.ui.components.inputs

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles

@Composable
fun PhotoInput(modifier: Modifier = Modifier,onAddPhoto: () -> Unit = {}) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Profile Photo"
        )
        Text(
            text = stringResource(R.string.add_photo),
            style = AppTextStyles.TitleLargeBold.copy(
                color = AppColors.Blue.BluePrimary
            ),
            modifier = Modifier
                .padding(top = 8.dp)
                .clickable { onAddPhoto.invoke() }
        )
    }
}
@Preview(showBackground = true)
@Composable
private fun PhotoInputPreview() {
    PhotoInput(onAddPhoto = {})
}