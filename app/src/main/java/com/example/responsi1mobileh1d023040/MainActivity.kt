package com.example.responsi1mobileh1d023040

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.fragment.app.Fragment
import com.example.responsi1mobileh1d023040.ui.fragment.MainDashboardFragment
import com.example.responsi1mobileh1d023040.ui.fragment.ClubHistoryFragment
import com.example.responsi1mobileh1d023040.ui.fragment.HeadCoachFragment
import com.example.responsi1mobileh1d023040.ui.fragment.TeamSquadFragment
import com.example.responsi1mobileh1d023040.viewmodel.TeamViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: TeamViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_dashboard)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, MainDashboardFragment())
                .commit()
        }

        viewModel.errorMessage.observe(this) { message ->
            if (!message.isNullOrEmpty()) {
                Toast.makeText(this, "API Error: $message", Toast.LENGTH_LONG).show()
            }
        }
    }

    fun navigateToDetail(destination: String) {
        val fragment: Fragment = when (destination) {
            "history" -> ClubHistoryFragment()
            "coach" -> HeadCoachFragment()
            "squad" -> TeamSquadFragment()
            else -> return
        }

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}