package com.example.nexoftstudycase.utils

import com.example.nexoftstudycase.common.model.User
import java.util.SortedMap

fun List<User>.groupByInitial(searchQuery: String): SortedMap<Char, List<User>> =
    filter { user ->
        (user.firstName + ' ' + user.lastName + user.phoneNumber)
            .lowercase()
            .contains(searchQuery.lowercase())
    }
        .groupBy {
            it.firstName.firstOrNull()
                ?.uppercaseChar() ?: '#'
        }
        .toSortedMap()
