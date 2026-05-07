package com.example.contacts.domain.usecase

import com.example.contacts.domain.model.Contact
import com.example.contacts.domain.repository.ContactRepository

class GetContactDetailsUseCase(
    private val contactRepository: ContactRepository,
) {
    fun execute(): Contact = contactRepository.getFavoriteWithoutPhoto()
}
