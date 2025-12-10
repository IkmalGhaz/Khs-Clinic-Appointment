package com.example.bookappointment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.bookappointment.model.BookingState
import com.example.bookappointment.ui.screens.*
import com.example.bookappointment.ui.theme.BookAppointmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BookAppointmentTheme {
                BookAppointmentApp()
            }
        }
    }
}

enum class Screen {
    ServiceSelection,
    DoctorSelection,
    TimeSelection,
    Confirmation
}

@Composable
fun BookAppointmentApp() {
    var string = "Siti" // Placeholder context
    var currentScreen by remember { mutableStateOf(Screen.ServiceSelection) }
    var bookingState by remember { mutableStateOf(BookingState()) }
    
    // Repository & Scope
    val bookingRepository = remember { com.example.bookappointment.repository.BookingRepository() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (currentScreen != Screen.Confirmation) { // Hide bottom bar on success screen per design
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { },
                        selected = true,
                        onClick = { /* Navigate Home */ }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.DateRange, contentDescription = "Appointments") },
                        label = { },
                        selected = false,
                        onClick = { /* Navigate Appointments */ }
                    )
                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                        label = { },
                        selected = false,
                        onClick = { /* Navigate Profile */ }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentScreen) {
                Screen.ServiceSelection -> {
                    ServiceSelectionScreen(
                        onServiceSelected = { service ->
                            bookingState = bookingState.copy(selectedService = service)
                            currentScreen = Screen.DoctorSelection
                        }
                    )
                }
                Screen.DoctorSelection -> {
                    DoctorSelectionScreen(
                        onDoctorSelected = { doctor ->
                            bookingState = bookingState.copy(selectedDoctor = doctor)
                            currentScreen = Screen.TimeSelection
                        },
                        onBack = { currentScreen = Screen.ServiceSelection }
                    )
                }
                Screen.TimeSelection -> {
                    TimeSelectionScreen(
                        currentDoctor = bookingState.selectedDoctor,
                        onDateTimeSelected = { date, time ->
                            // Update state
                            val finalBooking = bookingState.copy(selectedDate = date, selectedTime = time)
                            bookingState = finalBooking
                            
                            // Save to Firebase
                            scope.launch {
                                bookingRepository.addBooking(finalBooking)
                            }
                            
                            currentScreen = Screen.Confirmation
                        },
                        onBack = { currentScreen = Screen.DoctorSelection }
                    )
                }
                Screen.Confirmation -> {
                    ConfirmationScreen(
                        onHome = { 
                            // Reset state and go back to start
                            bookingState = BookingState()
                            currentScreen = Screen.ServiceSelection
                        }
                    )
                }
            }
        }
    }
}