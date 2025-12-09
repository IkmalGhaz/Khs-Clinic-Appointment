package com.example.viewappointment

data class Appointment(
    val id: String? = null,
    val name: String = "",
    val time: String = "",
    val status: AppointmentStatus = AppointmentStatus.UPCOMING,
    val profileImageUrl: String? = null
)

enum class AppointmentStatus {
    UPCOMING,
    COMPLETED,
    CANCELED
}
