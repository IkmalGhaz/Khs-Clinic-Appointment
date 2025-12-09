package com.example.viewappointment

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel

class AppointmentsViewModel : ViewModel() {
    private val repository = FirebaseRepository()
    val appointments: LiveData<List<Appointment>> = repository.getAppointments()
    val status: LiveData<String> = repository.status

    fun updateStatus(appointmentId: String, status: AppointmentStatus) {
        repository.updateStatus(appointmentId, status)
    }
}
