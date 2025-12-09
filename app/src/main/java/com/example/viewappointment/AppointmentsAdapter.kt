package com.example.viewappointment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class AppointmentsAdapter(
    private var appointments: List<Appointment>
) : RecyclerView.Adapter<AppointmentsAdapter.AppointmentViewHolder>() {

    class AppointmentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textName: android.widget.TextView = itemView.findViewById(R.id.text_name)
        val textTime: android.widget.TextView = itemView.findViewById(R.id.text_time)
        val imageProfile: android.widget.ImageView = itemView.findViewById(R.id.image_profile)
        val textStatus: android.widget.TextView = itemView.findViewById(R.id.text_status)
        val buttonCancel: android.widget.Button = itemView.findViewById(R.id.button_cancel)
        val viewStatusIndicator: android.view.View = itemView.findViewById(R.id.view_status_indicator)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppointmentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_appointment, parent, false)
        return AppointmentViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppointmentViewHolder, position: Int) {
        val appointment = appointments[position]
        val context = holder.itemView.context
        
        with(holder) {
            textName.text = appointment.name
            textTime.text = appointment.time
            
            // Set profile image if available, else placeholder (which is default in XML)
            // TODO: Load image from URL using Glide or Picasso
            if (!appointment.profileImageUrl.isNullOrEmpty()) {
                // Placeholder logic for now, or check for specific resource names if you want to support local testing
                // imageProfile.setImageResource(...) 
            }

            when (appointment.status) {
                AppointmentStatus.UPCOMING -> {
                    textStatus.text = "Confirmed"
                    textStatus.setTextColor(ContextCompat.getColor(context, android.R.color.holo_blue_dark)) 
                    textStatus.background = ContextCompat.getDrawable(context, R.drawable.bg_status_confirmed)
                    
                    buttonCancel.visibility = View.VISIBLE
                    buttonCancel.setOnClickListener {
                        val intent = android.content.Intent(context, CancelAppointmentActivity::class.java)
                        intent.putExtra("APPOINTMENT_ID", appointment.id)
                        intent.putExtra("APPOINTMENT_NAME", appointment.name)
                        intent.putExtra("APPOINTMENT_TIME", appointment.time)
                        context.startActivity(intent)
                    }
                    viewStatusIndicator.background = ContextCompat.getDrawable(context, R.drawable.shape_circle_blue)
                     textStatus.setTextColor(android.graphics.Color.parseColor("#2196F3"))
                }
                AppointmentStatus.COMPLETED -> {
                    textStatus.text = "Completed"
                    textStatus.background = ContextCompat.getDrawable(context, R.drawable.bg_status_completed)
                    textStatus.setTextColor(android.graphics.Color.parseColor("#4CAF50"))
                    
                    buttonCancel.visibility = View.GONE
                    viewStatusIndicator.background = ContextCompat.getDrawable(context, R.drawable.shape_circle_blue)
                }
                AppointmentStatus.CANCELED -> {
                    textStatus.text = "Canceled"
                    textStatus.background = ContextCompat.getDrawable(context, R.drawable.bg_status_canceled)
                    textStatus.setTextColor(android.graphics.Color.parseColor("#EF5350"))
                    
                    buttonCancel.visibility = View.GONE
                    viewStatusIndicator.background = ContextCompat.getDrawable(context, R.drawable.shape_circle_blue)
                }
            }
        }
    }

    override fun getItemCount() = appointments.size

    fun updateData(newAppointments: List<Appointment>) {
        appointments = newAppointments
        notifyDataSetChanged()
    }
}
