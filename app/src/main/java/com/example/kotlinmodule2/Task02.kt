package com.example.kotlinmodule2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.kotlinmodule2.ui.theme.KotlinModule2Theme

@Preview(
    name = "portrait",
    device = "spec:width=411dp,height=891dp,orientation=portrait",
    showSystemUi = true
)
@Preview(
    name = "landscape",
    device = "spec:width=411dp,height=891dp,orientation=landscape",
    showSystemUi = true
)
@Composable
fun HelloPreview() {
    KotlinModule2Theme {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Hello("Сейит")
        }
    }
}

@Preview(
    name = "round",
    device = "spec:width=200dp,height=200dp,isRound=true",
    showSystemUi = true,
    showBackground = true,
    backgroundColor = 0xFFFFFF00
)
@Composable
fun HelloRoundPreview() {
    KotlinModule2Theme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.Yellow,
            contentColor = Color.Black
        ) {
            Box(contentAlignment = Alignment.Center) {
                Hello("Сейит")
            }
        }
    }
}