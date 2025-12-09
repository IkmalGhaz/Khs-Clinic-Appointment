package com.example.viewappointment

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CancelAppointmentActivity : AppCompatActivity() {

    private lateinit var repository: FirebaseRepository
    private var appointmentId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cancel_appointment)

        repository = FirebaseRepository()
        
        // Retrieve data
        appointmentId = intent.getStringExtra("APPOINTMENT_ID")
        val name = intent.getStringExtra("APPOINTMENT_NAME") ?: "Unknown"
        val time = intent.getStringExtra("APPOINTMENT_TIME") ?: "Unknown"

        // Setup UI
        findViewById<TextView>(R.id.text_doctor_name).text = name
        // In a real app we might want to split or format this details text better.
        // For now adhering to design which shows Name, Time etc in a block.
        // The design shows "Friday, April 25... Doctor Name..."
        // We'll just display what we have for now.
        findViewById<TextView>(R.id.text_details).text = "$time\nDoctor Name: Dr. Farhan" // Static doctor name for now as it's not in model

        setupListeners()
    }

    private fun setupListeners() {
        val radioGroup = findViewById<RadioGroup>(R.id.radio_group_reason)
        val editOther = findViewById<EditText>(R.id.edit_reason_other)
        
        radioGroup.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.radio_other) {
                editOther.visibility = View.VISIBLE
            } else {
                editOther.visibility = View.GONE
            }
        }

        findViewById<View>(R.id.button_back).setOnClickListener { finish() }
        findViewById<Button>(R.id.button_back_nav).setOnClickListener { finish() }

        findViewById<Button>(R.id.button_confirm_cancel).setOnClickListener {
            val selectedId = radioGroup.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Please select a reason", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedId == R.id.radio_other && editOther.text.isEmpty()) {
                Toast.makeText(this, "Please write your reason", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            confirmCancellation()
        }
    }

    private fun confirmCancellation() {
        if (appointmentId != null) {
            // Update status in Firebase
            repository.updateStatus(appointmentId!!, AppointmentStatus.CANCELED)
            
            // Navigate to Success Screen
            val intent = Intent(this, CancellationSuccessActivity::class.java)
            startActivity(intent)
            finish() // Finish this activity so user can't go back to it
        } else {
            Toast.makeText(this, "Error: Appointment ID missing", Toast.LENGTH_SHORT).show()
        }
    }
}
