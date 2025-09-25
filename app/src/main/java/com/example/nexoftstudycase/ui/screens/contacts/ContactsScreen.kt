package com.example.nexoftstudycase.ui.screens.contacts

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.nexoftstudycase.ui.components.ContactsHeader
import com.example.nexoftstudycase.ui.components.NoContacts
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.common.enums.SuccessActions
import com.example.nexoftstudycase.common.model.User
import com.example.nexoftstudycase.ui.components.CustomToast
import com.example.nexoftstudycase.ui.components.GroupedContactList
import com.example.nexoftstudycase.ui.components.inputs.SearchInput
import com.example.nexoftstudycase.ui.components.modals.ModalBase
import com.example.nexoftstudycase.ui.components.modals.ContactDetailModal
import com.example.nexoftstudycase.ui.components.modals.DeleteConfirmationModal
import com.example.nexoftstudycase.ui.components.modals.EditContactModal
import com.example.nexoftstudycase.ui.components.modals.NewContactModal
import kotlinx.coroutines.delay


@SuppressLint("ConfigurationScreenWidthHeight")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactsScreen(viewModel: ContactsViewModel = hiltViewModel(), onDone: () -> Unit) {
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
    val userIsUpdated = stringResource(R.string.user_is_updated)
    val userIsDeleted = stringResource(R.string.user_is_deleted)


    fun saveContact(firstName: String, lastName: String, phoneNumber: String) {
        viewModel.createNew(firstName, lastName, phoneNumber)
    }

    fun editContact(user: User) {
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
                snackbarMessage = userIsUpdated
            }

            SuccessActions.DELETE -> {
                isDeleteContactSheetOpen = false
                viewModel.setSuccess(SuccessActions.NONE)
                snackbarMessage = userIsDeleted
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
            .background(color = AppColors.Gray.Gray50)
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

        snackbarMessage?.let {
            CustomToast(
                message = it,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 32.dp)
            )
        }

        if (isContactDetailSheetOpen) {
            ModalBase(
                sheetState = sheetState,
                modifier = Modifier
                    .height(sheetHeight)
                    .fillMaxWidth(),
                onDismissRequest = { isContactDetailSheetOpen = false },
                content = {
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

            )
        }
        if (isAddContactSheetOpen) {
            ModalBase(
                sheetState = sheetState,
                modifier = Modifier
                    .height(sheetHeight)
                    .fillMaxWidth(),
                onDismissRequest = { isAddContactSheetOpen = false },
                content = {
                    NewContactModal(
                        onBack = { isAddContactSheetOpen = false },
                        onDone = ::saveContact
                    )
                }

            )
        }
        if (isEditContactSheetOpen) {
            ModalBase(
                sheetState = sheetState,
                modifier = Modifier
                    .height(sheetHeight)
                    .fillMaxWidth(),
                onDismissRequest = { isEditContactSheetOpen = false },
                content = {
                    selectedContact?.let {
                        EditContactModal(
                            onBack = { isEditContactSheetOpen = false },
                            user = it,
                            onDone = ::editContact,
                        )
                    }
                }

            )

        }
        if (isDeleteContactSheetOpen) {
            ModalBase(
                sheetState = sheetState,
                modifier = Modifier
                    .height(smallSheetHeight)
                    .fillMaxWidth(),
                onDismissRequest = { isDeleteContactSheetOpen = false },
                content = {
                    DeleteConfirmationModal(
                        onNoClick = {
                            isDeleteContactSheetOpen = false
                        },
                        onYesClick = {
                            deleteContact(selectedContact)
                        }
                    )
                }

            )

        }

    }
}

@Preview
@Composable
private fun ContactScreenPreview(modifier: Modifier = Modifier) {
    ContactsScreen(onDone = {})
}
