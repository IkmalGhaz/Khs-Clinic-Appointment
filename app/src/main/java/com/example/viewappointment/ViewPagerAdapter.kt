package com.example.viewappointment

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> AppointmentsFragment.newInstance(AppointmentStatus.UPCOMING)
            1 -> AppointmentsFragment.newInstance(AppointmentStatus.COMPLETED)
            2 -> AppointmentsFragment.newInstance(AppointmentStatus.CANCELED)
            else -> AppointmentsFragment.newInstance(AppointmentStatus.UPCOMING)
        }
    }
}
