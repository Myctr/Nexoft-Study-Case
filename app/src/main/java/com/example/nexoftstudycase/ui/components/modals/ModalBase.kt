package com.example.nexoftstudycase.ui.components.modals

import androidx.compose.foundation.layout.Box

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalBase(
    modifier: Modifier = Modifier,
    onDismissRequest: () -> Unit,
    sheetState: SheetState,
    content: @Composable () -> Unit,
    dragHandle: @Composable (() -> Unit)? = null
) {
    ModalBottomSheet(
        onDismissRequest = { onDismissRequest.invoke() },
        sheetState = sheetState,
        dragHandle = dragHandle
    ) {
        Box(
            modifier = modifier
        ) {
            content()
        }
    }
}
