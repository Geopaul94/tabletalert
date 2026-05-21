package com.gp.tabletalert.presentation.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.gp.tabletalert.data.local.entity.DoseStatus
import com.gp.tabletalert.presentation.components.DoseCard
import com.gp.tabletalert.presentation.components.EmptyState
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(viewModel: HistoryViewModel = hiltViewModel()) {
    val selectedDate by viewModel.selectedDate.collectAsState()
    val logs by viewModel.logsForSelectedDate.collectAsState()
    val isToday = selectedDate == LocalDate.now()

    val takenCount = logs.count { it.status == DoseStatus.TAKEN }
    val totalCount = logs.size
    val progress = if (totalCount > 0) takenCount.toFloat() / totalCount else 0f

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("History") })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Date navigation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = viewModel::previousDay) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous day")
                }
                Text(
                    text = if (isToday) "Today"
                    else selectedDate.format(
                        DateTimeFormatter.ofPattern("EEE, MMM d", Locale.getDefault())
                    ),
                    style = MaterialTheme.typography.titleMedium
                )
                IconButton(
                    onClick = viewModel::nextDay,
                    enabled = !isToday
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next day")
                }
            }

            // Summary bar
            if (logs.isNotEmpty()) {
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "$takenCount / $totalCount taken",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            "${(progress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            if (logs.isEmpty()) {
                EmptyState(
                    icon = Icons.Default.DateRange,
                    title = "No doses recorded",
                    subtitle = "No medicines were scheduled on this day"
                )
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(logs, key = { it.id }) { log ->
                        // History view — no mark-as-taken
                        DoseCard(log = log, onMarkTaken = {})
                    }
                    item { Spacer(Modifier.height(16.dp)) }
                }
            }
        }
    }
}
