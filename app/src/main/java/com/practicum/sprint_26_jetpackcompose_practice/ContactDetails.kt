package com.practicum.sprint_26_jetpackcompose_practice

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.practicum.sprint_26_jetpackcompose_practice.ui.theme.Sprint_26JetpackCompose_PracticeTheme


@Composable
fun ContactDetails(
    contact: Contact,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.systemBars)
            .padding(horizontal = 32.dp, vertical = 24.dp),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
        ) {
            ContactPhoto(contact = contact)

            ContactName(
                contact = contact,
                modifier = Modifier.padding(top = 16.dp),
            )

            Column(modifier = Modifier.padding(top = 32.dp)) {
                ContactInfoRow(
                    title = stringResource(id = R.string.phone),
                    value = contact.phone,
                )

                ContactInfoRow(
                    title = stringResource(id = R.string.address),
                    value = contact.address,
                    modifier = Modifier.padding(top = 12.dp),
                )

                if (contact.email != null) {
                    ContactInfoRow(
                        title = stringResource(id = R.string.email),
                        value = contact.email,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun ContactPhoto(contact: Contact, modifier: Modifier = Modifier) {
    if (contact.imageRes != null) {
        Image(
            painter = painterResource(id = contact.imageRes),
            contentDescription = "${contact.name} ${contact.familyName}",
            contentScale = ContentScale.Crop,
            modifier = modifier.size(96.dp),
        )
    } else {
        val initials = (contact.name.take(1) + contact.familyName.take(1)).uppercase()

        Box(
            modifier = modifier.size(96.dp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = null,
                tint = Color(0xFF9E9E9E),
                modifier = Modifier.size(96.dp),
            )
            Text(
                text = initials,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                ),
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun ContactName(contact: Contact, modifier: Modifier = Modifier) {
    val firstLine = contact.name + " " + (contact.surname?:"")
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = firstLine,
            style = MaterialTheme.typography.titleMedium,
        )
        Row(
            modifier = Modifier.padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Text(
                text = contact.familyName,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
            if (contact.isFavorite) {
                Image(
                    painter = painterResource(id = android.R.drawable.star_big_on),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .size(20.dp),
                )
            }
        }
    }
}

@Composable
private fun ContactInfoRow(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "$title:",
            style = MaterialTheme.typography.bodyMedium.copy(
                fontStyle = FontStyle.Italic,
            ),
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp),
            textAlign = TextAlign.End,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f),
        )
    }
}

@Preview(
    showBackground = true,
    name = "ProfileWithoutPhotoPreview",
    showSystemUi = true,
)
@Composable
private fun ContactWithoutPhotoPreview() {
    val contact = Contact(
        name = "Евгений",
        surname = "Андреевич",
        familyName = "Лукашин",
        imageRes = null,
        isFavorite = true,
        phone = "+7 495 495 95 95",
        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
        email = "Elukashin@practicum.ru",
    )

    Sprint_26JetpackCompose_PracticeTheme {
        ContactDetails(contact = contact)
    }
}

@Preview(
    showBackground = true,
    name = "ProfileWithPhotoPreview",
    showSystemUi = true,
)
@Composable
private fun ContactWithPhotoPreview() {
    val contact = Contact(
        name = "Василий",
        surname = null,
        familyName = "Кузякин",
        imageRes = R.drawable.contact_photo,
        isFavorite = false,
        phone = "---",
        address = "Ивановская область, дер. Крутово, д. 4",
        email = null,
    )

    Sprint_26JetpackCompose_PracticeTheme {
        ContactDetails(contact = contact)
    }
}


