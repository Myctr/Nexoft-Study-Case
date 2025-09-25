package com.example.nexoftstudycase.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.nexoftstudycase.common.model.User
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nexoftstudycase.R
import com.example.nexoftstudycase.ui.theme.AppColors
import com.example.nexoftstudycase.ui.theme.AppTextStyles
import com.example.nexoftstudycase.utils.groupByInitial

@Composable
fun GroupedContactList(
    searchQuery: String,
    users: List<User>,
    contactOnPress: (User) -> Unit
) {
    val groupedUsers = users.groupByInitial(searchQuery)
    if (groupedUsers.isEmpty() && searchQuery.isNotEmpty()) {
        NoResults()
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxWidth()
        ) {
            groupedUsers.forEach { (initial, usersInGroup) ->
                item {
                    Text(
                        text = initial.toString(),
                        modifier = Modifier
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
                            color = AppColors.Gray.Gray300
                        ),
                    )
                }
                items(
                    items = usersInGroup,
                ) { user ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { contactOnPress(user) }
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
                            modifier = Modifier
                                .width(40.dp)
                                .height(40.dp)
                                .padding(horizontal = 2.dp)
                        )
                        Column(Modifier.padding(horizontal = 6.dp)) {
                            Text(
                                text = "${user.firstName} ${user.lastName}",
                                style = AppTextStyles.TitleMediumBold.copy(
                                    color = AppColors.Gray.Gray900
                                )
                            )
                            Text(
                                text = user.phoneNumber,
                                modifier = Modifier.padding(top = 4.dp),
                                style = AppTextStyles.BodyMedium.copy(
                                    color = AppColors.Gray.Gray500
                                )
                            )
                        }
                    }
                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
private fun GroupedContactListPreview() {
    val user = User(
        id = null,
        firstName = "Yasin",
        lastName = "Cotur",
        phoneNumber = "+9005555555555",
        profileImageUrl = ""
    )
    val users = List(5) {
        user
    }
    GroupedContactList(searchQuery = "", users = users, contactOnPress = {})
}