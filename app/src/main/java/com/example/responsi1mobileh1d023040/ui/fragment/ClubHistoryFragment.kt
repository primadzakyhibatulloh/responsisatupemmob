package com.example.responsi1mobileh1d023040.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.activityViewModels
import coil.load
import com.example.responsi1mobileh1d023040.R
import com.example.responsi1mobileh1d023040.viewmodel.TeamViewModel

class ClubHistoryFragment : Fragment() {

    private val viewModel: TeamViewModel by activityViewModels()

    private lateinit var ivStadiumBackground: ImageView
    private lateinit var ivClubCrest: ImageView
    private lateinit var tvHistoryText: TextView
    private lateinit var tvFounded: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_club_history, container, false)

        ivStadiumBackground = view.findViewById(R.id.iv_stadium_background)
        ivClubCrest = view.findViewById(R.id.iv_club_crest)
        tvHistoryText = view.findViewById(R.id.tv_history_text)
        tvFounded = view.findViewById(R.id.tv_club_founded)

        ivStadiumBackground.setImageResource(R.drawable.std)

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.teamData.observe(viewLifecycleOwner) { team ->
            team?.let {
                it.crest?.let { url ->
                    ivClubCrest.load(url) {
                        crossfade(true)
                        error(R.drawable.ic_coach_placeholder)
                    }
                }

                tvFounded.text = "Home Venue: ${it.venue ?: "N/A"}"

                tvHistoryText.text = getAngersSCOHistory()
            }
        }
    }

    private fun getAngersSCOHistory(): String {
        return """
            Angers SCO: Angers Sporting Club de l’Ouest, commonly known as Angers SCO, was founded on October 10, 1919, in the city of Angers, France. Originally established as Sporting Club du Crédit de l’Ouest by brothers Paul and Georges Fortin, who were directors of the Crédit de l’Ouest bank, the club later became open to the public under the simplified name Sporting Club de l’Ouest. From its early days, Angers SCO quickly gained recognition in regional competitions, particularly in the Anjou Basse-Loire championship, and became the main football club of the city after merging with Club Sport Jean Bouin in 1931.
            
            Angers SCO: After World War II, Angers SCO turned professional and began competing in Division 2. The club achieved its first promotion to Division 1 in 1956, marking the start of its golden period. A year later, in 1957, the team reached the Coupe de France final, though they lost 6-3 to Toulouse FC. During the 1960s, Angers SCO remained a solid top-flight team, finishing third in the 1966-67 season, its best league performance to date. The club’s growth during this era was also symbolized by the rise of Raymond Kopa, one of France’s greatest football legends, who began his professional career at Angers.
            
            Angers SCO: The following decades brought financial and sporting difficulties. Between the late 1970s and the 1990s, Angers oscillated between divisions, even dropping to the third tier of French football. Despite these setbacks, the club maintained its local identity and fan base, becoming a symbol of perseverance. Throughout the 2000s, Angers SCO gradually rebuilt itself, modernized its management and facilities, and laid the foundation for future success through youth development and financial stability.
            
            Angers SCO: A major resurgence came in 2015, when Angers earned promotion back to Ligue 1 after more than two decades. Their return was impressive, finishing ninth in their first season back and reaching the Coupe de France final again in 2017, exactly sixty years after their first appearance. Though relegated in the 2022-23 season, the club quickly bounced back, finishing second in Ligue 2 and returning to Ligue 1 for 2024-25. Today, Angers SCO plays its home matches at the Stade Raymond-Kopa, a stadium honoring its legendary player, and continues to represent determination, resilience, and the proud footballing tradition of western France.
        """.trimIndent()
    }
}