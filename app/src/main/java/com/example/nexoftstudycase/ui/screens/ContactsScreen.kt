package com.example.nexoftstudycase.ui.screens

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.ui.components.ContactsHeader
import com.example.nexoftstudycase.ui.components.NoContacts
import com.example.nexoftstudycase.ui.theme.AppColors
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nexoftstudycase.ui.components.GroupedContactList
import com.example.nexoftstudycase.ui.components.SearchInput
import com.example.nexoftstudycase.ui.modals.NewContactModal
import com.example.nexoftstudycase.ui.viewmodel.ContactsViewModel

@SuppressLint("ConfigurationScreenWidthHeight")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsScreen(viewModel: ContactsViewModel = viewModel(),onDone : () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    val users by viewModel.users.collectAsState()
    val isSuccess by viewModel.isSuccess.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    var isSheetOpen by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp
    val sheetHeight = screenHeight * 0.9f

    Log.d("isSuccess",isSuccess.toString())
    if(isSuccess){
        isSheetOpen = false
        viewModel.setSuccess(false)
        onDone()
    }

    fun createNewContactOnPress() {
        isSheetOpen = true
    }
    fun saveContactOnPress(firstName:String,lastName:String,phoneNumber:String) {
        viewModel.createNew(firstName,lastName,phoneNumber)
    }

    LaunchedEffect(Unit) {
        viewModel.getAll()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = AppColors.Gray50)
            .padding(16.dp)
    ) {
        ContactsHeader { createNewContactOnPress() }
        SearchInput(
            searchQuery = searchQuery,
            onSearchQueryChange = { newQuery -> searchQuery = newQuery }
        )

        if(users.isNotEmpty()){
            GroupedContactList(searchQuery,users)
        }

        if(!isLoading && users.isEmpty()){
            NoContacts { createNewContactOnPress() }
        }

    }

    if (isSheetOpen) {
        ModalBottomSheet(
            onDismissRequest = { isSheetOpen = false },

            sheetState = sheetState,
            dragHandle = null
        ) {
            Box(
                modifier = Modifier
                    .height(sheetHeight)
                    .fillMaxWidth()
            ) {
                NewContactModal(
                    onBack = { isSheetOpen = false },
                    onDone = ::saveContactOnPress
                )
            }
        }
    }
}