package com.thoth.app.presentation.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class PieSlice(val label: String, val value: Float, val color: Color)

@Composable
fun PieChart(slices: List<PieSlice>, modifier: Modifier = Modifier) {
    if (slices.isEmpty()) {
        Box(modifier.size(180.dp), contentAlignment = Alignment.Center) {
            Text("Sem dados", color = MaterialTheme.colorScheme.outline)
        }
        return
    }

    val total = slices.sumOf { it.value.toDouble() }.toFloat()

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Canvas(modifier = modifier.size(180.dp)) {
            val diameter = size.minDimension
            val topLeft  = androidx.compose.ui.geometry.Offset(
                (size.width  - diameter) / 2f,
                (size.height - diameter) / 2f
            )
            var startAngle = -90f
            slices.forEach { slice ->
                val sweep = if (total > 0f) (slice.value / total) * 360f else 0f
                drawArc(
                    color       = slice.color,
                    startAngle  = startAngle,
                    sweepAngle  = sweep,
                    useCenter   = true,
                    topLeft     = topLeft,
                    size        = Size(diameter, diameter)
                )
                startAngle += sweep
            }
        }

        Spacer(Modifier.height(8.dp))

        // Legenda
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            slices.forEach { slice ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Canvas(modifier = Modifier.size(12.dp)) {
                        drawCircle(color = slice.color)
                    }
                    Spacer(Modifier.width(6.dp))
                    val pct = if (total > 0f) (slice.value / total * 100).toInt() else 0
                    Text("${slice.label} ($pct%)", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}
