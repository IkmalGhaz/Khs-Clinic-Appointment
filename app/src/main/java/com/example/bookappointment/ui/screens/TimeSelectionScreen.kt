package com.example.bookappointment.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bookappointment.model.Doctor

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun TimeSelectionScreen(
    currentDoctor: Doctor?,
    onDateTimeSelected: (String, String) -> Unit,
    onBack: () -> Unit
) {
    // Current focus is December 2025 based on user request/image
    val month = "December"
    val year = 2025
    val minValidDay = 10
    // "Open up until only 1 month after" - focusing on Dec 2025 for this view as per single screen limit
    // but enabling scrolling logic.

    var selectedDay by remember { mutableIntStateOf(10) } // Default to first valid day
    var selectedTime by remember { mutableStateOf<String?>(null) }

    val timeSlots = listOf(
        "9:00am", "9:30am", "10:00am",
        "10:30am", "11:00am", "11:30am",
        "12:00pm", "12:30pm", "1:00pm",
        "1:30pm", "2:00pm", "2:30pm",
        "3:00pm", "3:30pm", "4:00pm"
    )

    // Calendar Data generation:
    // Dec 1, 2025 is a Monday.
    // Preceding empty slots for Sunday (0).
    // Days 1..31.
    val totalDays = 31
    val startOffset = 1 // 0=Sun, 1=Mon. Dec 1 2025 is Mon.

    // Flattened calendar grid list including empty start padding
    val calendarGridItems = buildList {
        repeat(startOffset) { add(null) } // Empty slots before the 1st
        (1..totalDays).forEach { add(it) }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA))
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- Header Section ---
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical=8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
                Text(
                    text = "Select Time Slot",
                    style = MaterialTheme.typography.titleLarge, // Adjusted to match image size approx
                    fontWeight = FontWeight.Bold
                )
                Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.Gray)
            }
        }

        // --- Doctor Section ---
        item {
            Column {
                Text(
                    text = "Request Appointment With",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                     shape = MaterialTheme.shapes.small,
                     colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F5F9)), // Light gray/blue tint
                     modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = currentDoctor?.name ?: "Dr. Farhan",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                         Text("v", fontWeight = FontWeight.Bold, color = Color.Gray)
                    }
                }
            }
        }

        // --- Calendar Section ---
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp) // Flat or subtle
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Month Navigation Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { /* Previous Month */ }, modifier = Modifier.size(24.dp)) {
                             Text("<", fontWeight = FontWeight.Bold, color = Color.Gray)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = "$month $year",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        IconButton(onClick = { /* Next Month */ }, modifier = Modifier.size(24.dp)) {
                             Text(">", fontWeight = FontWeight.Bold, color = Color.Gray)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Days Header (Su Mo Tu...)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        listOf("Su", "Mo", "Tu", "We", "Th", "Fr", "Sa").forEach {
                            Text(
                                text = it,
                                modifier = Modifier.width(36.dp),
                                textAlign = TextAlign.Center,
                                color = Color.Gray,
                                fontSize = 12.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Calendar Grid Logic
                    // We render rows manually since we are inside a LazyColumn item
                    val rows = calendarGridItems.chunked(7)
                    rows.forEach { week ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            for (i in 0 until 7) {
                                if (i < week.size) {
                                    val day = week[i]
                                    if (day == null) {
                                        Spacer(modifier = Modifier.width(36.dp))
                                    } else {
                                        val isBlocked = day < minValidDay
                                        val isSelected = day == selectedDay

                                        Box(
                                            modifier = Modifier
                                                .size(36.dp)
                                                .background(
                                                    color = if (isSelected) Color(0xFF448AFF) else Color.Transparent,
                                                    shape = MaterialTheme.shapes.small // Rounded square selection as per new image
                                                )
                                                .clickable(enabled = !isBlocked) { selectedDay = day },
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = day.toString(),
                                                color = when {
                                                    isSelected -> Color.White
                                                    isBlocked -> Color.LightGray
                                                    else -> Color.Black
                                                },
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                            )
                                        }
                                    }
                                } else {
                                    Spacer(modifier = Modifier.width(36.dp)) // Fill remaining row space
                                }
                            }
                        }
                    }
                }
            }
        }

        // --- Selected Date Text ---
        item {
            Text(
                text = buildString { append("Date    "); append("$selectedDay $month $year") },
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        // --- Time Slots Header ---
        item {
            Text(
                text = "Available Time Slots",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray
            )
        }

        // --- Time Slots Grid ---
        // Using FlowRow manually or chunks loop to keep scroll uniform in main LazyColumn
        // The image shows 3 columns.
        val timeRows = timeSlots.chunked(3)
        items(timeRows) { rowItems ->
             Row(
                 modifier = Modifier.fillMaxWidth(),
                 horizontalArrangement = Arrangement.spacedBy(12.dp)
             ) {
                 rowItems.forEach { time ->
                     val isSelected = selectedTime == time
                     Box(
                         modifier = Modifier
                             .weight(1f)
                             .height(48.dp)
                             .border(
                                 width = 1.dp,
                                 color = if (isSelected) Color(0xFF448AFF) else Color.LightGray,
                                 shape = MaterialTheme.shapes.medium
                             )
                             .background(
                                 color = if (isSelected) Color(0xFF448AFF).copy(alpha = 0.1f) else Color.Transparent,
                                 shape = MaterialTheme.shapes.medium
                             )
                             .clickable { selectedTime = time },
                         contentAlignment = Alignment.Center
                     ) {
                         Text(
                             text = time,
                             color = if (isSelected) Color(0xFF448AFF) else Color.Black,
                             fontWeight = FontWeight.SemiBold,
                             fontSize = 14.sp
                         )
                     }
                 }
                 // If row has less than 3 items, add spacers to maintain alignment
                 repeat(3 - rowItems.size) {
                      Spacer(modifier = Modifier.weight(1f))
                 }
             }
        }

        // --- Next Button ---
        item {
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    if (selectedTime != null) {
                        onDateTimeSelected("$selectedDay $month $year", selectedTime!!)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF448AFF)),
                shape = MaterialTheme.shapes.medium, // Changed to medium to match mockup button radius potentially
                enabled = selectedTime != null
            ) {
                Text("Next", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
             Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
