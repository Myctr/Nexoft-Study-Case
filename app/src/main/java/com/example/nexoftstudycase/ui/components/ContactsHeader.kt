package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles

@Composable
fun ContactsHeader (createNewContact: () -> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp, top = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = stringResource(R.string.contacts),
            style = AppTextStyles.HeadlineExtraBold
        )
        IconButton(
            onClick = { createNewContact() },
            modifier = Modifier
                .background(
                    color = AppColors.Blue.BluePrimary,
                    shape = CircleShape,
                )
                .size(24.dp),
        ) {
            Icon(
                Icons.Filled.Add,
                contentDescription = "",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
@Preview(showBackground = true)
@Composable
private fun ContactsHeaderPreview () {
    ContactsHeader (createNewContact = {})
}