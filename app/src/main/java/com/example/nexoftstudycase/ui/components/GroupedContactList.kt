package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.nexoftstudycase.data.model.User
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles

@Composable
fun GroupedContactList(searchQuery: String, users: List<User>) {
    val groupedUsers = users.filter { user ->
        (user.firstName + ' ' + user.lastName + user.phoneNumber).lowercase()
            .contains(searchQuery.lowercase())
    }
        .groupBy { it.firstName.firstOrNull()?.uppercaseChar() ?: '#' }
        .toSortedMap()

    if(groupedUsers.isEmpty() && searchQuery.isNotEmpty()){
        NoResults()
    }

    if(groupedUsers.isNotEmpty()){
        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {
            groupedUsers.forEach { (initial, usersInGroup) ->
                item {
                    Text(
                        text = initial.toString(),
                        Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(
                                    topStart = 8.dp,
                                    topEnd = 8.dp,
                                    bottomEnd = 0.dp,
                                    bottomStart = 0.dp
                                )
                            )
                            .padding(10.dp),
                        style = AppTextStyles.TitleMediumSemiBold.copy(
                            color = AppColors.Gray300
                        ),

                        )
                }
                items(usersInGroup) { user ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(
                                    topStart = 0.dp,
                                    topEnd = 0.dp,
                                    bottomEnd = 8.dp,
                                    bottomStart = 8.dp
                                )
                            )
                            .padding(vertical = 12.dp, horizontal = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.profile),
                            contentDescription = "Profile picture",
                            Modifier
                                .width(40.dp)
                                .height(40.dp)
                                .padding(horizontal = 2.dp)
                        )
                        Column(Modifier.padding(horizontal = 6.dp)) {
                            Text(
                                text = "${user.firstName} ${user.lastName}",
                                style = AppTextStyles.TitleMediumBold.copy(
                                    color = AppColors.Gray900
                                )
                            )
                            Text(
                                text = user.phoneNumber,
                                modifier = Modifier.padding(top = 4.dp),
                                style = AppTextStyles.BodyMedium.copy(
                                    color = AppColors.Gray500
                                )
                            )
                        }
                    }
                }
            }
        }
    }

}