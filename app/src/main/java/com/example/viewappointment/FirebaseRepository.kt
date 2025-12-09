package com.example.viewappointment

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class FirebaseRepository {
    private val database: DatabaseReference = FirebaseDatabase.getInstance().getReference("appointments")

    private val _status = MutableLiveData<String>()
    val status: LiveData<String> = _status

    fun getAppointments(): LiveData<List<Appointment>> {
        val appointmentsLiveData = MutableLiveData<List<Appointment>>()
        _status.postValue("Connecting to Firebase...")
        
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (!snapshot.exists()) {
                    _status.postValue("No appointments found in database.")
                    appointmentsLiveData.value = emptyList()
                    return
                }
                
                val appointmentList = mutableListOf<Appointment>()
                try {
                    for (appointmentSnapshot in snapshot.children) {
                        val appointment = appointmentSnapshot.getValue(Appointment::class.java)
                        if (appointment != null) {
                            val finalAppointment = if (appointment.id.isNullOrEmpty()) {
                                appointment.copy(id = appointmentSnapshot.key)
                            } else {
                                appointment
                            }
                            appointmentList.add(finalAppointment)
                        }
                    }
                    _status.postValue("Loaded ${appointmentList.size} appointments.")
                    appointmentsLiveData.value = appointmentList
                } catch (e: Exception) {
                    _status.postValue("Error parsing data: ${e.message}")
                }
            }

            override fun onCancelled(error: DatabaseError) {
                _status.postValue("Database Error: ${error.message}")
            }
        })
        return appointmentsLiveData
    }

    fun updateStatus(appointmentId: String, status: AppointmentStatus) {
        database.child(appointmentId).child("status").setValue(status)
    }
    
    // Helper to add dummy data if needed
    fun addAppointment(appointment: Appointment) {
        val key = database.push().key
        if (key != null) {
            val appointmentWithId = appointment.copy(id = key)
            database.child(key).setValue(appointmentWithId)
        }
    }
}
