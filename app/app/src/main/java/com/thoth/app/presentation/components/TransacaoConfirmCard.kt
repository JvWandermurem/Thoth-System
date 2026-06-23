package com.thoth.app.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.thoth.app.data.remote.dto.TransacaoDto

@Composable
fun TransacaoConfirmCard(
    transacoes: List<TransacaoDto>,
    onConfirmar: () -> Unit,
    onEditar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                "Confirmar ${transacoes.size} transação(ões)?",
                style = MaterialTheme.typography.titleSmall
            )

            transacoes.forEach { t ->
                TransacaoRow(t)
            }

            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick  = onEditar,
                    modifier = Modifier.weight(1f)
                ) { Text("Editar") }

                Button(
                    onClick  = onConfirmar,
                    modifier = Modifier.weight(1f)
                ) { Text("Confirmar tudo") }
            }
        }
    }
}

@Composable
private fun TransacaoRow(t: TransacaoDto) {
    val corTipo = if (t.tipo == "ENTRADA") Color(0xFF2E7D32) else Color(0xFFC62828)
    val bgTipo  = if (t.tipo == "ENTRADA") Color(0xFFE8F5E9) else Color(0xFFFFEBEE)

    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                t.banco?.nome ?: "Banco",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                t.categoria?.nome ?: "Categoria",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.outline
            )
        }
        Column(horizontalAlignment = androidx.compose.ui.Alignment.End) {
            Text(
                "R$ %.2f".format(t.valor),
                style = MaterialTheme.typography.bodyMedium
            )
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = bgTipo
            ) {
                Text(
                    t.tipo,
                    color    = corTipo,
                    style    = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }
    }
}
