package com.example.bookappointment.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bookappointment.model.Service

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServiceSelectionScreen(
    onServiceSelected: (Service) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    
    // Mock Data
    val services = listOf(
        Service("1", "Medical Check-Up"),
        Service("2", "Addiction Check-Up"),
        Service("3", "Vaccination"),
        Service("4", "Ear Suction"),
        Service("5", "Wound Care"),
        Service("6", "Mental Health"),
        Service("7", "Laboratory Testing"),
        Service("8", "Health Screening"),
        Service("9", "Consultation"),
        Service("10", "Child Health")
    )

    val filteredServices = services.filter { 
        it.name.contains(searchQuery, ignoreCase = true) 
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White) // Ensure white bg
            .padding(24.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Hello Siti",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Gray
                )
                Text(
                    text = "Services",
                    style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                    color = Color.Black
                )
            }
            // Avatar placeholder
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.Gray, shape = MaterialTheme.shapes.extraLarge)
            ) {
                 // Image would go here
            }
        }
        
        // Date "26 Mei 2025" placeholder text aligned to right?
        // Design has it below title or as a subheader. Sticking to simple structure.
        Text(
             text = "26 May 2025",
             style = MaterialTheme.typography.bodySmall,
             color = Color.LightGray,
             modifier = Modifier.align(Alignment.End)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Search Bar
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp),
                shape = MaterialTheme.shapes.extraLarge,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF5F5F5),
                    unfocusedContainerColor = Color(0xFFF5F5F5),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            Spacer(modifier = Modifier.width(12.dp))
            // Filter Icon Button
             Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color.Transparent, shape = MaterialTheme.shapes.medium), // Or simple icon
                contentAlignment = Alignment.Center
            ) {
                 Icon(
                     imageVector = Icons.Default.Settings, // Placeholder for filter sliders
                     contentDescription = "Filter",
                     tint = Color.Black
                 )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Service List
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(filteredServices) { service ->
                ServiceCard(service = service, onClick = { onServiceSelected(service) })
            }
        }
    }
}

@Composable
fun ServiceCard(service: Service, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp) // Fixed height for uniformity
            .clickable { onClick() },
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)), // Very light gray
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp) // Flat style as per design
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = service.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black.copy(alpha = 0.8f)
            )
        }
    }
}
