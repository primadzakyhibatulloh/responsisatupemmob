package com.example.responsi1mobileh1d023040.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.activityViewModels
import com.example.responsi1mobileh1d023040.R
import com.example.responsi1mobileh1d023040.model.Coach
import com.example.responsi1mobileh1d023040.viewmodel.TeamViewModel

class HeadCoachFragment : Fragment() {

    private val viewModel: TeamViewModel by activityViewModels()

    private lateinit var tvCoachName: TextView
    private lateinit var tvCoachNationality: TextView
    private lateinit var tvCoachBirthDate: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_head_coach, container, false)

        tvCoachName = view.findViewById(R.id.tv_coach_name)
        tvCoachNationality = view.findViewById(R.id.tv_coach_nationality)
        tvCoachBirthDate = view.findViewById(R.id.tv_coach_birth_date)

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.teamData.observe(viewLifecycleOwner) { team ->
            val coach: Coach? = team?.coach
            displayCoachData(coach)
        }
    }

    private fun displayCoachData(coach: Coach?) {
        if (coach != null) {
            tvCoachName.text = coach.name
            tvCoachNationality.text = "Nationality: ${coach.nationality ?: "-"}"
            tvCoachBirthDate.text = "Born: ${coach.dateOfBirth ?: "-"}"
            // Note: Gambar pelatih dimuat di XML (app:srcCompat="@drawable/coach")
        } else {
            tvCoachName.text = "Coach data not available."
            tvCoachNationality.text = ""
            tvCoachBirthDate.text = ""
        }
    }
}