package br.edu.ifsp.scl.sc3034119.trucoscoreboard

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import br.edu.ifsp.scl.sc3034119.trucoscoreboard.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val activityMainBinding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private val LIMIT_OF_POINTS = 12
    private val HAND_OF_ELEVEN = 11

    private var scoreTeamA = 0
    private var scoreTeamB = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(activityMainBinding.root)
    }

    private fun calculateNewScore(currentScore: Int, pointsToAdd: Int): Int {
        return minOf(currentScore + pointsToAdd, LIMIT_OF_POINTS)
    }

    private fun resetPoints() {
        scoreTeamA = 0
        scoreTeamB = 0
    }

    private fun getMatchWinner(scoreOne: Int, scoreTwo: Int): String? {
        return when {
            scoreOne >= LIMIT_OF_POINTS -> "Equipe A"
            scoreTwo >= LIMIT_OF_POINTS -> "Equipe B"
            else -> null
        }
    }
}