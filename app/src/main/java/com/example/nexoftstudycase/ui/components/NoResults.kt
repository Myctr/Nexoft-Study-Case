package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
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
            text = stringResource(R.string.no_results),
            style = AppTextStyles.HeadlineBold.copy(
                color = AppColors.Gray.Gray950
            ),
            modifier = Modifier.padding(bottom = 4.dp)
        )
        Text(
            text = stringResource(R.string.the_user_you_are_looking_for_could_not_be_found),
            style = AppTextStyles.TitleLargeMedium.copy(
                color = AppColors.Gray.Gray900
            ),
            textAlign = TextAlign.Center
        )
    }
}
@Preview(showBackground = true)
@Composable
private fun NoResultsPreview() {
    NoResults()
}