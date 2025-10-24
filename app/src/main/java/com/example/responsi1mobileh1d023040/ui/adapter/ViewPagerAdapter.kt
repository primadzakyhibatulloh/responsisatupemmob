package com.example.responsi1mobileh1d023040.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.responsi1mobileh1d023040.ui.fragment.ClubHistoryFragment
import com.example.responsi1mobileh1d023040.ui.fragment.HeadCoachFragment
import com.example.responsi1mobileh1d023040.ui.fragment.TeamSquadFragment

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ClubHistoryFragment()
            1 -> HeadCoachFragment()
            2 -> TeamSquadFragment()
            else -> throw IllegalArgumentException("Invalid position")
        }
    }
}