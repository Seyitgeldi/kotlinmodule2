package com.example.kotlinmodule2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(name = "Variant 1", showBackground = true, widthDp = 360)
@Composable
fun TextVariant1() {
    Text(
        text = stringResource(R.string.compose_description),
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        color = Color.Green,
        fontSize = 16.sp,
        fontStyle = FontStyle.Italic,
        textAlign = TextAlign.Center
    )
}

@Preview(name = "Variant 2", showBackground = true, widthDp = 360)
@Composable
fun TextVariant2() {
    Text(
        text = stringResource(R.string.compose_description),
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}

@Preview(name = "Variant 3", showBackground = true, widthDp = 360)
@Composable
fun TextVariant3() {
    Text(
        text = stringResource(R.string.compose_description),
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Green)
            .padding(8.dp),
        color = Color.Black,
        fontSize = 24.sp,
        textDecoration = TextDecoration.Underline,
        style = TextStyle(
            textIndent = TextIndent(firstLine = 48.sp)
        )
    )
}