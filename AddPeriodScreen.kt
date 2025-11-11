package com.example.pinkc2.screens
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pinkc2.data.User
import com.example.pinkc2.viewmodel.PeriodViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPeriodScreen(
    currentUser: User?,
    periodViewModel: PeriodViewModel,
    onBack: () -> Unit,
    onSuccess: () -> Unit
) {
    val addRecordState by periodViewModel.addRecordState.collectAsState()
    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }
    var symptoms by remember { mutableStateOf("") }
    var mood by remember { mutableStateOf("") }
    var flowIntensity by remember { mutableStateOf("Medium") }
    var isFlowExpanded by remember { mutableStateOf(false) }

    val flowOptions = listOf("Light", "Medium", "Heavy")

    LaunchedEffect(addRecordState) {
        if (addRecordState is com.example.pinkc2.viewmodel.AddRecordState.Success) {
            onSuccess()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Period Record 📝") },
                navigationIcon = {
                    Button(
                        onClick = onBack,
                        modifier = Modifier.padding(start = 8.dp)
                    ) {
                        Text("⬅️ Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Track your period 🌸",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Keeping records helps predict your next cycle accurately!",
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Date Inputs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = startDate,
                    onValueChange = { startDate = it },
                    label = { Text("Start Date 📅") },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("YYYY-MM-DD") }
                )

                OutlinedTextField(
                    value = endDate,
                    onValueChange = { endDate = it },
                    label = { Text("End Date 📅") },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("YYYY-MM-DD") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Flow Intensity Dropdown
            ExposedDropdownMenuBox(
                expanded = isFlowExpanded,
                onExpandedChange = { isFlowExpanded = !isFlowExpanded }
            ) {
                OutlinedTextField(
                    value = flowIntensity,
                    onValueChange = {},
                    label = { Text("Flow Intensity 💧") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    readOnly = true,
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = isFlowExpanded)
                    }
                )
                ExposedDropdownMenu(
                    expanded = isFlowExpanded,
                    onDismissRequest = { isFlowExpanded = false }
                ) {
                    flowOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                flowIntensity = option
                                isFlowExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Symptoms
            OutlinedTextField(
                value = symptoms,
                onValueChange = { symptoms = it },
                label = { Text("Symptoms 🤒") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Cramps, headache, bloating...") },
                singleLine = false,
                maxLines = 3
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Mood
            OutlinedTextField(
                value = mood,
                onValueChange = { mood = it },
                label = { Text("Mood 😊") },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Happy, tired, emotional...") }
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Quick Date Buttons
            Text(
                text = "Quick Dates:",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(0, -1, -2).forEach { daysAgo ->
                    val calendar = Calendar.getInstance()
                    calendar.add(Calendar.DAY_OF_YEAR, daysAgo)
                    val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                    val dateString = dateFormat.format(calendar.time)

                    Button(
                        onClick = {
                            startDate = dateString
                            val endCalendar = Calendar.getInstance()
                            endCalendar.time = calendar.time
                            endCalendar.add(Calendar.DAY_OF_YEAR, 4) // Default 5-day period
                            endDate = dateFormat.format(endCalendar.time)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = when (daysAgo) {
                                0 -> "Today"
                                -1 -> "Yesterday"
                                else -> calendar.get(Calendar.DAY_OF_MONTH).toString()
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Submit Button
            if (addRecordState is com.example.pinkc2.viewmodel.AddRecordState.Loading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
            } else {
                Button(
                    onClick = {
                        currentUser?.id?.let { userId ->
                            periodViewModel.addPeriodRecord(
                                userId = userId,
                                startDate = startDate,
                                endDate = endDate,
                                symptoms = symptoms,
                                mood = mood,
                                flowIntensity = flowIntensity
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    enabled = startDate.isNotEmpty() && endDate.isNotEmpty()
                ) {
                    Text("Save Period Record 💾", fontSize = 16.sp)
                }
            }

            // Show error if any
            if (addRecordState is com.example.pinkc2.viewmodel.AddRecordState.Error) {
                val error = (addRecordState as com.example.pinkc2.viewmodel.AddRecordState.Error).message
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Error: $error",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}