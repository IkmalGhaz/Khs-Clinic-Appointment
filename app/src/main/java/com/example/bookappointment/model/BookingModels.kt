package com.example.bookappointment.model

import androidx.compose.ui.graphics.vector.ImageVector

data class Service(
    val id: String,
    val name: String,
    val category: String = "General",
    val color: ULong = 0xFFFFFFFFu // Default white
)

data class Doctor(
    val id: String,
    val name: String,
    val specialty: String,
    val rating: Double = 4.8,
    val gender: String = "Male" // To help select placeholder image
)

data class BookingState(
    val selectedService: Service? = null,
    val selectedDoctor: Doctor? = null,
    val selectedDate: String? = null,
    val selectedTime: String? = null
)
