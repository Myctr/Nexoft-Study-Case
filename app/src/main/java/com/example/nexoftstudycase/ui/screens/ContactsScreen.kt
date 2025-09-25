package com.example.nexoftstudycase.ui.screens

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.ui.components.ContactsHeader
import com.example.nexoftstudycase.ui.components.NoContacts
import com.example.nexoftstudycase.ui.theme.AppColors
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nexoftstudycase.data.model.SuccessActions
import com.example.nexoftstudycase.data.model.User
import com.example.nexoftstudycase.ui.components.CustomDragHandler
import com.example.nexoftstudycase.ui.components.GroupedContactList
import com.example.nexoftstudycase.ui.components.SearchInput
import com.example.nexoftstudycase.ui.components.SnackBar
import com.example.nexoftstudycase.ui.modals.ContactDetailModal
import com.example.nexoftstudycase.ui.modals.DeleteConfirmationModal
import com.example.nexoftstudycase.ui.modals.EditContactModal
import com.example.nexoftstudycase.ui.modals.NewContactModal
import com.example.nexoftstudycase.ui.viewmodel.ContactsViewModel
import kotlinx.coroutines.delay


@SuppressLint("ConfigurationScreenWidthHeight")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsScreen(viewModel: ContactsViewModel = viewModel(), onDone: () -> Unit) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedContact: User? by remember { mutableStateOf(null) }

    val users by viewModel.users.collectAsState()
    val successAction by viewModel.successAction.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    var snackbarMessage by remember { mutableStateOf<String?>(null) }

    var isAddContactSheetOpen by remember { mutableStateOf(false) }
    var isContactDetailSheetOpen by remember { mutableStateOf(false) }
    var isEditContactSheetOpen by remember { mutableStateOf(false) }
    var isDeleteContactSheetOpen by remember { mutableStateOf(false) }


    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp
    val sheetHeight = screenHeight * 0.9f
    val smallSheetHeight = screenHeight * 0.25f


    fun saveContact(firstName: String, lastName: String, phoneNumber: String) {
        viewModel.createNew(firstName, lastName, phoneNumber)
    }

    fun editContact(user: User) {
        Log.d("EditContact", user.toString())
        if (user.id !== null) {
            viewModel.updateUser(user)
        }

    }

    fun deleteContact(user: User?) {
        if (user?.id !== null) {
            viewModel.deleteUser(user.id)
        }
    }


    fun contactOnPress(user: User) {
        Log.d("ContactOnPress", user.toString())
        selectedContact = user
        isContactDetailSheetOpen = true
    }

    fun createNewContactOnPress() {
        isAddContactSheetOpen = true
    }

    fun editContactOnPress() {
        isContactDetailSheetOpen = false
        isEditContactSheetOpen = true
    }

    fun deleteContactOnPress() {
        isContactDetailSheetOpen = false
        isDeleteContactSheetOpen = true
    }



    LaunchedEffect(Unit) {
        viewModel.getAll()
    }
    LaunchedEffect(successAction) {
        when (successAction) {
            SuccessActions.ADD -> {
                isAddContactSheetOpen = false
                viewModel.setSuccess(SuccessActions.NONE)
                onDone()
            }

            SuccessActions.EDIT -> {
                isEditContactSheetOpen = false
                viewModel.setSuccess(SuccessActions.NONE)
                snackbarMessage = "User is updated!"
            }

            SuccessActions.DELETE -> {
                isDeleteContactSheetOpen = false
                viewModel.setSuccess(SuccessActions.NONE)
                snackbarMessage = "User is deleted!"
            }

            else -> {}
        }
    }
    LaunchedEffect(snackbarMessage) {
        if (snackbarMessage != null) {
            delay(5000)
            snackbarMessage = null
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = AppColors.Gray50)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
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
                NoContacts { isAddContactSheetOpen = true }
            }
        }

        if (snackbarMessage != null) {
            SnackBar(
                message = snackbarMessage!!,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            )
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
                        editContactOnPress = {
                            editContactOnPress()
                        },
                        deleteContactOnPress = {
                            deleteContactOnPress()
                        }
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
                        onDone = ::saveContact
                    )
                }
            }
        }
        if (isEditContactSheetOpen) {
            ModalBottomSheet(
                onDismissRequest = { isEditContactSheetOpen = false },
                sheetState = sheetState,
                dragHandle = null
            ) {
                Box(
                    modifier = Modifier
                        .height(sheetHeight)
                        .fillMaxWidth()
                ) {
                    EditContactModal(
                        onBack = { isEditContactSheetOpen = false },
                        user = selectedContact!!,
                        onDone = ::editContact,
                    )
                }
            }
        }
        if (isDeleteContactSheetOpen) {
            ModalBottomSheet(
                onDismissRequest = { isDeleteContactSheetOpen = false },
                sheetState = sheetState,
                dragHandle = {
                    CustomDragHandler()
                }


            ) {
                Box(
                    modifier = Modifier
                        .height(smallSheetHeight)
                        .fillMaxWidth()

                ) {
                    DeleteConfirmationModal(
                        onNoClick = {
                            isDeleteContactSheetOpen = false
                        },
                        onYesClick = {
                            deleteContact(selectedContact)
                        }
                    )
                }
            }
        }

    }

}