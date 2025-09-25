package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CustomDragHandler () {
    Box(
        modifier = Modifier
            .background(Color.White)
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 12.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.18f)
                .height(4.dp)
                .background(Color.LightGray, shape = RoundedCornerShape(2.dp))
                .align(androidx.compose.ui.Alignment.Center)
        )
    }
}