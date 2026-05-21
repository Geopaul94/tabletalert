package com.gp.tabletalert.presentation.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gp.tabletalert.domain.model.Medicine
import com.gp.tabletalert.ui.theme.AlertOrange
import com.gp.tabletalert.ui.theme.AlertOrangeContainer

@Composable
fun LowStockBanner(medicines: List<Medicine>, modifier: Modifier = Modifier) {
    if (medicines.isEmpty()) return

    val names = medicines.joinToString(", ") { "${it.name} (${it.stockCount})" }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = AlertOrangeContainer)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = "Low stock",
                tint = AlertOrange
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Low stock: $names",
                style = MaterialTheme.typography.bodyMedium,
                color = AlertOrange
            )
        }
    }
}
