package com.example.responsi1mobileh1d023040.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.responsi1mobileh1d023040.R
import com.example.responsi1mobileh1d023040.model.Squad

class PlayerAdapter(
    private val playerList: List<Squad>,
    private val clickListener: (Squad) -> Unit
) : RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder>() {

    class PlayerViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val playerName: TextView = view.findViewById(R.id.tv_player_name)
        val playerNationality: TextView = view.findViewById(R.id.tv_player_nationality)
        val playerCard: CardView = view.findViewById(R.id.player_card)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlayerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_player, parent, false)
        return PlayerViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlayerViewHolder, position: Int) {
        val player = playerList[position]

        holder.playerName.text = player.name
        holder.playerNationality.text = player.nationality

        val positionKey = player.position?.uppercase()

        val color = when (positionKey) {
            "GOALKEEPER" -> Color.parseColor("#FFD700")

            "DEFENCE", "DEFENDER", "CENTRE-BACK", "LEFT-BACK", "RIGHT-BACK" ->
                Color.parseColor("#4169E1")

            "MIDFIELD", "MIDFIELDER", "CENTRAL MIDFIELD", "DEFENSIVE MIDFIELD", "ATTACKING MIDFIELD" ->
                Color.parseColor("#3CB371")

            "OFFENCE", "ATTACK", "FORWARD", "CENTRE-FORWARD", "RIGHT WINGER", "LEFT WINGER" ->
                Color.parseColor("#DC143C")

            else -> Color.LTGRAY
        }

        holder.playerCard.setCardBackgroundColor(color)

        holder.itemView.setOnClickListener {
            clickListener(player)
        }
    }

    override fun getItemCount() = playerList.size
}