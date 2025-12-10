package com.example.bookappointment.repository

import com.example.bookappointment.model.BookingState
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class BookingRepository {
    private val db = FirebaseFirestore.getInstance()
    private val bookingsCollection = db.collection("bookings")

    suspend fun addBooking(booking: BookingState): Boolean {
        return try {
            // Convert BookingState to a map or save directly if it's a simple data class
            // Ideally we create a dedicated entity, but BookingState works if Serializable or simple
            // We'll create a map to be safe and clean or just pass the object
            
            val bookingData = hashMapOf(
                "serviceName" to (booking.selectedService?.name ?: "Unknown"),
                "doctorName" to (booking.selectedDoctor?.name ?: "Unknown"),
                "date" to (booking.selectedDate ?: ""),
                "time" to (booking.selectedTime ?: ""),
                "timestamp" to com.google.firebase.Timestamp.now()
            )

            bookingsCollection.add(bookingData).addOnSuccessListener {
                android.util.Log.d("BookingRepo", "Booking added with ID: ${it.id}")
            }.addOnFailureListener { e ->
                android.util.Log.w("BookingRepo", "Error adding booking", e)
            }.await()
            true
        } catch (e: Exception) {
            android.util.Log.e("BookingRepo", "Exception adding booking", e)
            e.printStackTrace()
            false
        }
    }
}
