package com.gp.tabletalert.presentation.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.gp.tabletalert.presentation.components.DoseCard
import com.gp.tabletalert.presentation.components.EmptyState
import com.gp.tabletalert.presentation.components.LowStockBanner
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel()) {
    val schedule by viewModel.todaySchedule.collectAsState()
    val lowStock by viewModel.lowStockMedicines.collectAsState()
    val today = LocalDate.now()
        .format(DateTimeFormatter.ofPattern("EEE, MMM d", Locale.getDefault()))

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("MediCare", style = MaterialTheme.typography.titleLarge)
                        Text(today, style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            LowStockBanner(medicines = lowStock)

            if (schedule.isEmpty()) {
                EmptyState(
                    icon = Icons.Default.Favorite,
                    title = "No doses scheduled today",
                    subtitle = "Tap Add to add your first medicine"
                )
            } else {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Today's Schedule  •  ${schedule.size} dose(s)",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(Modifier.height(4.dp))
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(schedule, key = { it.id }) { log ->
                        DoseCard(
                            log = log,
                            onMarkTaken = {
                                viewModel.markDoseTaken(log.id, log.medicineId)
                            }
                        )
                    }
                    item { Spacer(Modifier.height(16.dp)) }
                }
            }
        }
    }
}
