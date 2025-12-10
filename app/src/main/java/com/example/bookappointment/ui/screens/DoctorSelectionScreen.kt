package com.example.bookappointment.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bookappointment.model.Doctor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorSelectionScreen(
    onDoctorSelected: (Doctor) -> Unit,
    onBack: () -> Unit
) {
    // Mock Data
    val doctors = listOf(
        Doctor("1", "Dr. Farhan", "Orthopedics Specialist"),
        Doctor("2", "Dr. Athirah", "Orthopedics Specialist", gender = "Female"),
        Doctor("3", "Dr. Taufik", "Orthopedics Specialist"),
        Doctor("4", "Dr. Nur Khadijah", "Orthopedics Specialist", gender = "Female")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp)
    ) {
        // App Bar / Header
        Box(modifier = Modifier.fillMaxWidth()) {
             // We can use a custom row to stack "26 Mei 2025" or put it next to "Select Doctor"
        }

        Text(
            text = "Hello Siti",
            style = MaterialTheme.typography.titleMedium,
            color = Color.Gray
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = "Select Doctor",
                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                color = Color.Black
            )
             Text(
                 text = "26 May 2025",
                 style = MaterialTheme.typography.bodySmall,
                 color = Color.LightGray,
                 modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        
        // Avatar placeholder top right
         Box(
            modifier = Modifier
                .align(Alignment.End)
                .offset(y = (-50).dp) // Roughly positioning it up like in the design if we had a relative layout
                .size(48.dp)
                .background(Color.Gray, shape = MaterialTheme.shapes.extraLarge)
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(20.dp),
             contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(doctors) { doctor ->
                DoctorCard(doctor = doctor, onClick = { onDoctorSelected(doctor) })
            }
        }
    }
}

@Composable
fun DoctorCard(doctor: Doctor, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .clickable { onClick() },
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp) // Manual shadow via modifier or elevation
    ) {
        // Shadow wrapper if needed, but for simplicity using Card elevation
        Box(modifier = Modifier.fillMaxSize().padding(12.dp)) {
             Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Large Avatar
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(
                             if(doctor.gender == "Female") Color(0xFFE0F7FA) else Color(0xFFE3F2FD), 
                             shape = MaterialTheme.shapes.large
                        ),
                    contentAlignment = Alignment.Center
                ){
                    // Placeholder icon
                     Icon(
                         Icons.Default.Person, 
                         contentDescription = null, 
                         tint =  if(doctor.gender == "Female") Color(0xFF006064) else Color(0xFF0D47A1),
                         modifier = Modifier.size(40.dp)
                     )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = doctor.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = doctor.specialty,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.LightGray
                    )
                }

                // Arrow Button
                IconButton(
                    onClick = onClick,
                    modifier = Modifier
                        .background(Color.Black, shape = MaterialTheme.shapes.small)
                        .size(40.dp)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Select",
                        tint = Color.White
                    )
                }
            }
        }
    }
}
