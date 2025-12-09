package com.example.viewappointment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager

class AppointmentsFragment : Fragment() {

    private lateinit var status: AppointmentStatus
    private lateinit var viewModel: AppointmentsViewModel
    private lateinit var adapter: AppointmentsAdapter

    companion object {
        private const val ARG_STATUS = "status"

        fun newInstance(status: AppointmentStatus): AppointmentsFragment {
            val fragment = AppointmentsFragment()
            val args = Bundle()
            args.putSerializable(ARG_STATUS, status)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        status = arguments?.getSerializable(ARG_STATUS) as? AppointmentStatus ?: AppointmentStatus.UPCOMING
        viewModel = androidx.lifecycle.ViewModelProvider(this)[AppointmentsViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_appointments_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.recycler_view_appointments)
        recyclerView.layoutManager = LinearLayoutManager(context)
        
        adapter = AppointmentsAdapter(emptyList())
        recyclerView.adapter = adapter

        val textStatus = view.findViewById<android.widget.TextView>(R.id.text_status_message)

        // Observe LiveData
        viewModel.appointments.observe(viewLifecycleOwner) { allAppointments ->
            // Filter by current tab status
            val filteredList = allAppointments.filter { it.status == status }
            adapter.updateData(filteredList)
            
            if (filteredList.isEmpty()) {
                textStatus.visibility = View.VISIBLE
                textStatus.text = "No ${status.name} appointments"
            } else {
                textStatus.visibility = View.GONE
            }
        }
        
        viewModel.status.observe(viewLifecycleOwner) { message ->
            // Only show general status if list is also empty, effectively just for debugging "Loading" or "Error"
            // If we have data, we usually don't care about "Loaded X items" unless debugging.
            // But if it's an error, we want to see it.
            if (adapter.itemCount == 0 && !message.startsWith("Loaded")) {
                 textStatus.text = message
                 textStatus.visibility = View.VISIBLE
            } else if (message.startsWith("Error") || message.startsWith("Database Error")) {
                 android.widget.Toast.makeText(context, message, android.widget.Toast.LENGTH_LONG).show()
            }
        }
    }


}
