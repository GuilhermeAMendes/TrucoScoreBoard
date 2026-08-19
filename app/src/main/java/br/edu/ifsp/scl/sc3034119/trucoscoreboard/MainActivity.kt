package br.edu.ifsp.scl.sc3034119.trucoscoreboard

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.edu.ifsp.scl.sc3034119.trucoscoreboard.databinding.ActivityMainBinding

private const val LIMIT_OF_POINTS = 12
private const val HAND_OF_ELEVEN = 11

class MainActivity : AppCompatActivity() {

    private val activityMainBinding: ActivityMainBinding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private var scoreTeamA = 0
    private var scoreTeamB = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(activityMainBinding.root)

        with(activityMainBinding) {

            btnPlusOneA.setOnClickListener {
                scoreTeamA = calculateNewScore(scoreTeamA, 1)
                drawingInformation()
            }

            btnPlusThreeA.setOnClickListener {
                scoreTeamA = calculateNewScore(scoreTeamA, 3)
                drawingInformation()
            }

            btnPlusOneB.setOnClickListener {
                scoreTeamB = calculateNewScore(scoreTeamB, 1)
                drawingInformation()
            }

            btnPlusThreeB.setOnClickListener {
                scoreTeamB = calculateNewScore(scoreTeamB, 3)
                drawingInformation()
            }

            btnReset.setOnClickListener {
                resetPoints()
                drawingInformation()
            }
        }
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

    private fun getSystemMessage(scoreOne: Int, scoreTwo: Int, matchWinner: String?): String {
        return when {
            matchWinner != null -> "Vencedor: $matchWinner!"
            scoreOne == HAND_OF_ELEVEN && scoreTwo == HAND_OF_ELEVEN -> "Mão de Ferro! (Ambas com 11)"
            scoreOne == HAND_OF_ELEVEN -> "Equipe A na Mão de 11!"
            scoreTwo == HAND_OF_ELEVEN -> "Equipe B na Mão de 11!"
            else -> ""
        }
    }

    private fun drawingInformation(){
        with(activityMainBinding){
            tvScoreTeamA.text = scoreTeamA.toString()
            tvScoreTeamB.text = scoreTeamB.toString()

            val matchWinner = getMatchWinner(scoreTeamA, scoreTeamB)
            val isEndGame = matchWinner != null

            val alertMessage = getSystemMessage(scoreTeamA, scoreTeamB, matchWinner)
            tvAlertMessage.text = alertMessage

            if (isEndGame) {
                tvAlertMessage.setTextColor(Color.GREEN)
            } else {
                tvAlertMessage.setTextColor(Color.RED)
            }

            val isActionsEnabled = !isEndGame
            btnPlusOneA.isEnabled = isActionsEnabled
            btnPlusThreeA.isEnabled = isActionsEnabled
            btnPlusOneB.isEnabled = isActionsEnabled
            btnPlusThreeB.isEnabled = isActionsEnabled

        }
    }
}