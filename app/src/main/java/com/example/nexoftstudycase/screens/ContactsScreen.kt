import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.components.ContactsHeader
import com.example.nexoftstudycase.ui.theme.AppColors


@Composable
fun ContactsScreen() {
    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = AppColors.Gray50)
            .padding(16.dp)
    ) {
        ContactsHeader()
        SearchInput(searchQuery=searchQuery, onSearchQueryChange = { newQuery ->
            searchQuery = newQuery
        }, )
    }
}
