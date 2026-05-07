package com.example.contacts.domain.repository

import com.example.contacts.domain.model.Contact

interface ContactRepository {
    fun getFavoriteWithoutPhoto(): Contact
    fun getNonFavoriteWithPhoto(): Contact
}
