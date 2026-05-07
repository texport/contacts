package com.example.contacts.data.repository

import com.example.contacts.R
import com.example.contacts.domain.model.Contact
import com.example.contacts.domain.repository.ContactRepository

class ContactRepositoryImpl : ContactRepository {
    override fun getFavoriteWithoutPhoto(): Contact = Contact(
        name = "Евгений",
        surname = "Андреевич",
        familyName = "Лукашин",
        imageRes = R.drawable.person_photo,
        isFavorite = true,
        phone = "+7 495 495 95 95",
        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
        email = "ELukashin@practicum.ru",
    )

    override fun getNonFavoriteWithPhoto(): Contact = Contact(
        name = "Василий",
        surname = null,
        familyName = "Кузякин",
        imageRes = R.drawable.person_photo,
        isFavorite = false,
        phone = "---",
        address = "Ивановская область, дер. Крутово, д. 4",
        email = null,
    )
}
