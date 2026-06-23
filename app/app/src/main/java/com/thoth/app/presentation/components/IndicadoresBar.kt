package com.thoth.app.presentation.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.thoth.app.domain.model.Indicador

@Composable
fun IndicadoresBar(indicadores: Indicador?, isLoading: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        if (isLoading) {
            repeat(4) { IndicadorSkeleton() }
        } else if (indicadores != null) {
            IndicadorCard("Selic",  "%.2f%%".format(indicadores.selic))
            IndicadorCard("CDI",    "%.2f%%".format(indicadores.cdi))
            IndicadorCard("Dólar",  "R$ %.2f".format(indicadores.dolar))
            IndicadorCard("Euro",   "R$ %.2f".format(indicadores.euro))
        }
    }
}

@Composable
private fun IndicadorCard(label: String, value: String) {
    Surface(
        shape  = RoundedCornerShape(8.dp),
        color  = MaterialTheme.colorScheme.primaryContainer,
        modifier = Modifier.width(88.dp)
    ) {
        Column(
            modifier            = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer)
            Text(value, style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
    }
}

@Composable
private fun IndicadorSkeleton() {
    Surface(
        shape  = RoundedCornerShape(8.dp),
        color  = MaterialTheme.colorScheme.surfaceVariant,
        modifier = Modifier.size(width = 88.dp, height = 48.dp)
    ) {}
}
