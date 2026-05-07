package com.example.contacts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.contacts.data.repository.ContactRepositoryImpl
import com.example.contacts.domain.usecase.GetContactDetailsUseCase
import com.example.contacts.presentation.contactdetails.ContactDetails
import com.example.contacts.ui.theme.ContactsTheme

class MainActivity : ComponentActivity() {
    private val contactRepository = ContactRepositoryImpl()
    private val getContactDetailsUseCase = GetContactDetailsUseCase(contactRepository)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContactsTheme {
                ContactDetails(contact = getContactDetailsUseCase.execute())
            }
        }
    }
}
