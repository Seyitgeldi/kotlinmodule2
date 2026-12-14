package com.example.kotlinmodule2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ContactInfo(
    name: String,
    surname: String,
    patronymic: String,
    phone: String,
    address: String,
    centered: Boolean = false
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (centered) {
            Alignment.CenterHorizontally
        } else {
            Alignment.Start
        }
    ) {
        val align = if (centered) {
            TextAlign.Center
        } else {
            TextAlign.Start
        }

        Text("Имя: $name", fontSize = 14.sp)
        Text("Фамилия: $surname", fontSize = 14.sp)
        Text("Отчество: $patronymic", fontSize = 14.sp)
        Text("Мобильный телефон: $phone", fontSize = 14.sp)
        Text(
            text = "Адрес: $address",
            fontSize = 14.sp,
            textAlign = align
        )
    }
}

@Preview(
    name = "Variant 1 - Column",
    showBackground = true,
    widthDp = 360
)
@Composable
fun ContactVariant1() {
    ContactInfo(
        name = "Иван",
        surname = "Иванов",
        patronymic = "Иванович",
        phone = "+7 (000) 000-00-01",
        address = "г. Москва, ул. Примерная, д. 1"
    )
}

@Composable
fun ContactCard(
    name: String,
    surname: String,
    patronymic: String,
    phone: String,
    address: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp)
    ) {
        ContactInfo(
            name = name,
            surname = surname,
            patronymic = patronymic,
            phone = phone,
            address = address,
            centered = true
        )
    }
}

@Preview(
    name = "Variant 2 - Column",
    showBackground = true,
    widthDp = 360
)
@Composable
fun ContactVariant2() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ContactCard(
            "Иван", "Иванов", "Иванович",
            "+7 (000) 000-00-01",
            "г. Москва, ул. Примерная, д. 1"
        )

        ContactCard(
            "Пётр", "Петров", "Петрович",
            "+7 (000) 000-00-02",
            "г. Москва, ул. Примерная, д. 2"
        )

        ContactCard(
            "Алексей", "Сидоров", "Алексеевич",
            "+7 (000) 000-00-03",
            "г. Москва, ул. Примерная, д. 3"
        )
    }
}

@Preview(
    name = "Variant 3 - Row",
    showBackground = true,
    widthDp = 360
)
@Composable
fun ContactVariant3() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.weight(1f)) {
            ContactInfo(
                name = "Иван",
                surname = "Иванов",
                patronymic = "Иванович",
                phone = "+7 (000) 000-00-01",
                address = "г. Москва, ул. Примерная, д. 1",
                centered = true
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Image(
            painter = painterResource(R.drawable.circle),
            contentDescription = "Изображение контакта",
            modifier = Modifier.size(48.dp)
        )
    }
}