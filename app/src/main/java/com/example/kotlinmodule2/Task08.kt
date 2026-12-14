package com.example.kotlinmodule2

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WaterTracker() {
    var waterCount by rememberSaveable {
        mutableIntStateOf(0)
    }

    var daysCount by rememberSaveable {
        mutableIntStateOf(0)
    }

    val primaryColor = Color(0xFF415F91)
    val secondaryColor = Color(0xFF565F71)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = primaryColor
            ),
            onClick = {
                waterCount += 250
            }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            colors = ButtonDefaults.buttonColors(
                containerColor = primaryColor
            ),
            onClick = {
                if (waterCount >= 1500) {
                    daysCount++
                } else {
                    daysCount = 0
                }

                waterCount = 0
            }
        ) {
            Text("Завершить день")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Дней подряд: $daysCount",
            fontSize = 20.sp,
            color = secondaryColor
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WaterTrackerPreview() {
    WaterTracker()
}