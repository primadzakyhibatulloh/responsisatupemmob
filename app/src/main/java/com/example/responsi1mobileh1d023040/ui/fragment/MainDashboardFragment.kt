package com.example.responsi1mobileh1d023040.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.fragment.app.activityViewModels
import coil.load
import com.example.responsi1mobileh1d023040.MainActivity
import com.example.responsi1mobileh1d023040.R
import com.example.responsi1mobileh1d023040.viewmodel.TeamViewModel

class MainDashboardFragment : Fragment() {

    private val viewModel: TeamViewModel by activityViewModels()

    private lateinit var ivStadiumBackground: ImageView
    private lateinit var ivClubCrest: ImageView
    private lateinit var tvTeamName: TextView
    private lateinit var tvShortDesc: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_main_dashboard, container, false)

        ivStadiumBackground = view.findViewById(R.id.iv_stadium_background)
        ivClubCrest = view.findViewById(R.id.iv_club_crest)
        tvTeamName = view.findViewById(R.id.tv_team_name)
        tvShortDesc = view.findViewById(R.id.tv_short_desc)

        val cardHistory = view.findViewById<CardView>(R.id.card_history)
        val cardCoach = view.findViewById<CardView>(R.id.card_head_coach)
        val cardSquad = view.findViewById<CardView>(R.id.card_team_squad)

        cardHistory.setOnClickListener { (activity as MainActivity).navigateToDetail("history") }
        cardCoach.setOnClickListener { (activity as MainActivity).navigateToDetail("coach") }
        cardSquad.setOnClickListener { (activity as MainActivity).navigateToDetail("squad") }

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.teamData.observe(viewLifecycleOwner) { team ->
            team?.let {
                tvTeamName.text = it.name

                ivStadiumBackground.setImageResource(R.drawable.std)

                it.crest?.let { url ->
                    ivClubCrest.load(url) {
                        crossfade(true)
                        error(R.drawable.ic_coach_placeholder)
                    }
                }

                tvShortDesc.text = getAngersSCOShortDescription(it.founded, it.venue)
            }
        }
    }

    private fun getAngersSCOShortDescription(founded: Int?, venue: String?): String {
        return """
            Angers SCO: Angers Sporting Club de l'Ouest is a historic French association football club 
            based in Angers, Pays de la Loire. The club was officially founded on October 10, 
            ${founded ?: "1919"}, and has a proud tradition in French football, competing in Ligue 1 and Ligue 2. 
            The team plays its home matches at the **Stade Raymond Kopa** (${venue ?: "N/A"}), known for its passionate local support. 
            Angers SCO is recognized for its determination and resilience, symbolizing the footballing tradition of western France.
        """.trimIndent()
    }
}