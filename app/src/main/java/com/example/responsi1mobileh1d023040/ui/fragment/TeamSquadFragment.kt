package com.example.responsi1mobileh1d023040.ui.fragment

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.responsi1mobileh1d023040.R
import com.example.responsi1mobileh1d023040.model.Squad
import com.example.responsi1mobileh1d023040.ui.adapter.PlayerAdapter
import com.example.responsi1mobileh1d023040.viewmodel.TeamViewModel

class TeamSquadFragment : Fragment() {

    private val viewModel: TeamViewModel by activityViewModels()

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvEmpty: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_team_squad, container, false)

        recyclerView = view.findViewById(R.id.rv_squad)
        progressBar = view.findViewById(R.id.squad_progress_bar)
        tvEmpty = view.findViewById(R.id.tv_squad_empty)

        recyclerView.layoutManager = LinearLayoutManager(context)

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            tvEmpty.visibility = View.GONE
        }

        viewModel.teamData.observe(viewLifecycleOwner) { team ->
            if (team != null) {
                val players = team.squad.filter {
                    it.role == null || it.role != "COACH" && it.position != null && it.position.isNotBlank()
                }

                if (players.isNotEmpty()) {
                    recyclerView.adapter = PlayerAdapter(players) { player ->
                        showPlayerDetails(player)
                    }
                    tvEmpty.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE
                } else {
                    recyclerView.visibility = View.GONE
                    tvEmpty.visibility = View.VISIBLE
                    tvEmpty.text = "No player data found in the API response."
                }
            } else {
                recyclerView.visibility = View.GONE
                tvEmpty.visibility = View.VISIBLE
                tvEmpty.text = "Failed to load team data."
            }
        }
    }

    private fun showPlayerDetails(player: Squad) {
        val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_player_details, null)

        dialogView.findViewById<TextView>(R.id.tv_detail_name).text = player.name
        dialogView.findViewById<TextView>(R.id.tv_detail_birthdate).text = player.dateOfBirth
        dialogView.findViewById<TextView>(R.id.tv_detail_nationality).text = player.nationality
        dialogView.findViewById<TextView>(R.id.tv_detail_position).text = player.position

        AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setPositiveButton("Close", null)
            .show()
    }
}