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
import com.example.nexoftstudycase.data.model.User
import com.example.nexoftstudycase.ui.components.GroupedContactList
import com.example.nexoftstudycase.ui.components.SearchInput
import com.example.nexoftstudycase.ui.modals.ContactDetailModal
import com.example.nexoftstudycase.ui.modals.NewContactModal
import com.example.nexoftstudycase.ui.viewmodel.ContactsViewModel

@SuppressLint("ConfigurationScreenWidthHeight")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsScreen(viewModel: ContactsViewModel = viewModel(), onDone: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedContact: User? by remember { mutableStateOf(null) }

    val users by viewModel.users.collectAsState()
    val isSuccess by viewModel.isSuccess.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    var isAddContactSheetOpen by remember { mutableStateOf(false) }
    var isContactDetailSheetOpen by remember { mutableStateOf(false) }
    var isEditContactSheetOpen by remember { mutableStateOf(false) }
    

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp
    val sheetHeight = screenHeight * 0.9f

    Log.d("isSuccess", isSuccess.toString())
    if (isSuccess) {
        isAddContactSheetOpen = false
        viewModel.setSuccess(false)
        onDone()
    }

    fun createNewContactOnPress() {
        isAddContactSheetOpen = true
    }

    fun saveContactOnPress(firstName: String, lastName: String, phoneNumber: String) {
        viewModel.createNew(firstName, lastName, phoneNumber)
    }

    fun contactOnPress(user: User) {
        Log.d("ContactOnPress", user.toString())
        selectedContact = user
        isContactDetailSheetOpen = true
    }

    fun deleteContactOnPress() {

    }

    fun editContactOnPress() {}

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

        if (users.isNotEmpty()) {
            GroupedContactList(searchQuery, users, ::contactOnPress)
        }

        if (!isLoading && users.isEmpty()) {
            NoContacts { createNewContactOnPress() }
        }

    }

    if (isContactDetailSheetOpen) {
        ModalBottomSheet(
            onDismissRequest = { isContactDetailSheetOpen = false },
            sheetState = sheetState,
            dragHandle = null
        ) {
            Box(
                modifier = Modifier
                    .height(sheetHeight)
                    .fillMaxWidth()
            ) {
                ContactDetailModal(
                    user = selectedContact,
                    editContactOnPress = ::editContactOnPress,
                    deleteContactOnPress = ::deleteContactOnPress
                )
            }
        }
    }

    if (isAddContactSheetOpen) {
        ModalBottomSheet(
            onDismissRequest = { isAddContactSheetOpen = false },

            sheetState = sheetState,
            dragHandle = null
        ) {
            Box(
                modifier = Modifier
                    .height(sheetHeight)
                    .fillMaxWidth()
            ) {
                NewContactModal(
                    onBack = { isAddContactSheetOpen = false },
                    onDone = ::saveContactOnPress
                )
            }
        }
    }



}