package com.myhaki.myhaki.screens


import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp


@Composable
fun StepIndicator(
    steps: List<String>,
    currentStep: Int
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        steps.forEachIndexed { index, title ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(title, color = Color.Black)
                Spacer(modifier = Modifier.height(18.dp))
                Canvas(
                    modifier = Modifier
                        .size(30.dp)
                ) {
                    drawCircle(
                        color = if (index == currentStep) Color(0xFF660000) else Color(0xFFA87352),
                        radius = size.minDimension / 7f,
                        style = Stroke(width = if (index == currentStep) size.minDimension else 28.dp.toPx())
                    )
                    if (index == currentStep) {
                        drawCircle(
                            color = Color(0xFF621616),
                            radius = size.minDimension / 2f
                        )
                    }
                }
            }




            if (index < steps.lastIndex) {
                Canvas(
                    modifier = Modifier
                        .width(100.dp)
                        .height(2.dp)
                        .offset(0.dp,24.dp)
                        .align(Alignment.CenterVertically)
                ) {
                    drawLine(
                        color = Color(0xFF621616),
                        start = Offset(0f, size.height/2),
                        end = Offset(size.width, size.height/2),
                        strokeWidth = 2.dp.toPx()
                    )
                }
            }
        }
    }
}
