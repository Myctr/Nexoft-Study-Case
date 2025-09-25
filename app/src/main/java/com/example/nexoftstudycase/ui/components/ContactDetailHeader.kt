package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Dp
import com.example.nexoftstudycase.ui.theme.AppColors

@Composable
private fun CustomDropdownMenuItem(
    text: String,
    color: Color = AppColors.Gray900,
    onClick: () -> Unit,

) {
    Row (
        Modifier
            .fillMaxWidth()
            .width(165.dp)
            .padding(vertical = 11.dp)
            .clickable { onClick() }
    ) {
        Text(text = text, color = color)

    }
}

@Composable
fun ContactDetailHeader(
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {},
    dividerColor: Color = AppColors.Gray100,
    dividerThickness: Dp = 1.dp
) {
    var expanded by remember { mutableStateOf(false) }

    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Box {
            IconButton(onClick = { expanded = true }) {
                Icon(
                    Icons.Filled.MoreVert,
                    contentDescription = "Settings",
                    tint = AppColors.Gray900,
                    modifier = Modifier.size(24.dp)
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(8.dp)
                    )
            ) {
                Row (
                    Modifier
                        .fillMaxWidth()
                        .width(165.dp)
                        .padding(vertical = 11.dp, horizontal = 16.dp)
                        .clickable { onEdit() },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Edit", color = AppColors.Gray900)
                    Icon(
                        Icons.Outlined.Edit,
                        contentDescription = "Edit",
                        tint = AppColors.Gray900,
                        modifier = Modifier.size(24.dp)
                    )
                }

                HorizontalDivider(
                    color = dividerColor,
                    thickness = dividerThickness
                )
                Row (
                    Modifier
                        .fillMaxWidth()
                        .width(165.dp)
                        .padding(vertical = 11.dp, horizontal = 16.dp)
                        .clickable { onDelete() },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Delete", color = AppColors.Red_Delete)
                    Icon(
                        Icons.Outlined.Delete,
                        contentDescription = "Delete",
                        tint = AppColors.Red_Delete,
                        modifier = Modifier.size(24.dp)
                    )
                }

            }
        }
    }
}