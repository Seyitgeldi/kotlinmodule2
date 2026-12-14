package com.example.kotlinmodule2

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun Hello(name: String?) {
    Text(
        text = if (name != null) {
            "Привет, $name!"
        } else {
            "Имя не задано"
        }
    )
}