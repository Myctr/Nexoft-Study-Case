import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.ui.components.ContactsHeader
import com.example.nexoftstudycase.ui.components.NoContacts
import com.example.nexoftstudycase.ui.theme.AppColors
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nexoftstudycase.ui.viewmodel.ContactsViewModel

@Composable
fun ContactsScreen(viewModel: ContactsViewModel = viewModel()) {
    var searchQuery by remember { mutableStateOf("") }
    val users by viewModel.users.collectAsState()


    LaunchedEffect(Unit) {
        viewModel.fetchUsers()
    }



    fun createNewContactOnPress () {
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = AppColors.Gray50)
            .padding(16.dp)
    ) {
        ContactsHeader()
        SearchInput(searchQuery=searchQuery, onSearchQueryChange = { newQuery ->
            searchQuery = newQuery
        },)
        NoContacts { createNewContactOnPress() }
    }
}
