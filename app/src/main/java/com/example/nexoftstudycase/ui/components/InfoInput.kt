package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.focus.onFocusChanged
import com.example.nexoftstudycase.ui.theme.AppTextStyles
import com.example.nexoftstudycase.ui.theme.AppColors

@Composable
fun InfoInput(
    value: String,
    onValueChange: ((String) -> Unit)? = null,
    placeholder: String = "",
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    var isFocused by remember { mutableStateOf(false) }

    val borderColor = when {
        !enabled -> AppColors.Gray100
        isFocused -> AppColors.Gray950
        else -> AppColors.Gray200
    }
    val textColor = AppColors.Gray950
    val placeholderColor = AppColors.Gray400

    Box(modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, borderColor, RoundedCornerShape(8.dp))
                .background(Color.White, RoundedCornerShape(8.dp))
        ) {
            BasicTextField(
                value = value,
                onValueChange = { onValueChange?.invoke(it) ?: Unit },
                enabled = enabled,
                singleLine = true,
                maxLines = 1,
                textStyle = AppTextStyles.TitleMediumSemiBold.copy(
                    color = textColor
                ),
                cursorBrush = SolidColor(Color.Black),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .onFocusChanged { focusState ->
                        isFocused = focusState.isFocused
                    },
                decorationBox = { innerTextField ->
                    Box(
                        contentAlignment = Alignment.CenterStart
                    ) {
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = AppTextStyles.TitleMediumSemiBold,
                                color = placeholderColor
                            )
                        }
                        innerTextField()
                    }
                }
            )
        }
    }
}