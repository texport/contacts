package com.example.contacts.presentation.contactdetails

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.contacts.R
import com.example.contacts.data.repository.ContactRepositoryImpl
import com.example.contacts.domain.model.Contact
import com.example.contacts.ui.theme.ContactsTheme

@Composable
fun ContactDetails(
    contact: Contact,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ContactAvatar(contact = contact)
        Spacer(modifier = Modifier.height(12.dp))

        val fullName = listOf(contact.name, contact.surname, contact.familyName)
            .filterNotNull()
            .joinToString(" ")

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Text(
                text = fullName,
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
            )
            if (contact.isFavorite) {
                Spacer(modifier = Modifier.size(6.dp))
                Icon(
                    painter = painterResource(id = android.R.drawable.star_big_on),
                    contentDescription = null,
                    tint = Color(0xFFFFC107),
                    modifier = Modifier.size(18.dp),
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        InfoRow(label = stringResource(id = R.string.phone), value = contact.phone)
        Spacer(modifier = Modifier.height(12.dp))
        InfoRow(label = stringResource(id = R.string.address), value = contact.address)

        contact.email?.let {
            Spacer(modifier = Modifier.height(12.dp))
            InfoRow(label = stringResource(id = R.string.email), value = it)
        }
    }
}

@Composable
private fun ContactAvatar(contact: Contact) {
    if (contact.imageRes != null) {
        Image(
            painter = painterResource(id = contact.imageRes),
            contentDescription = null,
            modifier = Modifier.size(width = 90.dp, height = 70.dp),
            contentScale = ContentScale.Crop,
        )
        return
    }

    val initials = buildString {
        append(contact.name.take(1))
        append(contact.familyName.take(1))
    }.uppercase()

    Box(contentAlignment = Alignment.Center) {
        Icon(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(54.dp),
        )
        Text(
            text = initials,
            color = Color(0xFF4B5563),
            fontWeight = FontWeight.Medium,
        )
    }
}

@Composable
private fun InfoRow(
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = "$label:",
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.End,
        )
        Spacer(modifier = Modifier.size(8.dp))
        Text(
            text = value,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Preview(showBackground = true, name = "ProfileWithoutPhotoPreview")
@Composable
private fun ContactDetailsFavoritePreview() {
    ContactsTheme {
        ContactDetails(contact = ContactRepositoryImpl().getFavoriteWithoutPhoto())
    }
}

@Preview(showBackground = true, name = "ProfileWithPhotoPreview")
@Composable
private fun ContactDetailsWithPhotoPreview() {
    ContactsTheme {
        ContactDetails(contact = ContactRepositoryImpl().getNonFavoriteWithPhoto())
    }
}
