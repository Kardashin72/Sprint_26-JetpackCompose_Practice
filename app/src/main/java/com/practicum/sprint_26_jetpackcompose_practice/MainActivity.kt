package com.practicum.sprint_26_jetpackcompose_practice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.practicum.sprint_26_jetpackcompose_practice.Contact
import com.practicum.sprint_26_jetpackcompose_practice.ContactDetails
import com.practicum.sprint_26_jetpackcompose_practice.ui.theme.Sprint_26JetpackCompose_PracticeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Sprint_26JetpackCompose_PracticeTheme {
                ContactDetails(
                    contact = Contact(
                        name = "Евгений",
                        surname = "Андреевич",
                        familyName = "Лукашин",
                        imageRes = null,
                        isFavorite = true,
                        phone = "+7 495 495 95 95",
                        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                        email = "Elukashin@practicum.ru",
                    ),
                )
            }
        }
    }
}