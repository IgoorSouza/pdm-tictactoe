package com.igor.tictactoe

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView
    private lateinit var btnReiniciar: Button
    private lateinit var btnReiniciarPlacar: Button
    private lateinit var board: Array<Array<TextView>>
    private lateinit var tvScoreX: TextView
    private lateinit var tvScoreO: TextView

    private var currentPlayer = "X"
    private var gameActive = true
    private var scoreX = 0
    private var scoreO = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.tvStatus)
        tvScoreX = findViewById(R.id.tvScoreX)
        tvScoreO = findViewById(R.id.tvScoreO)
        btnReiniciar = findViewById(R.id.btnReiniciar)
        btnReiniciarPlacar = findViewById(R.id.btnReiniciarPlacar)

        board = arrayOf(
            arrayOf(findViewById(R.id.cell00), findViewById(R.id.cell01), findViewById(R.id.cell02)),
            arrayOf(findViewById(R.id.cell10), findViewById(R.id.cell11), findViewById(R.id.cell12)),
            arrayOf(findViewById(R.id.cell20), findViewById(R.id.cell21), findViewById(R.id.cell22))
        )

        for (i in 0..2) {
            for (j in 0..2) {
                board[i][j].setOnClickListener {
                    if (board[i][j].text.isEmpty() && gameActive) {
                        board[i][j].text = currentPlayer

                        if (currentPlayer == "X") {
                            board[i][j].setTextColor(resources.getColor(android.R.color.holo_blue_dark, null))
                        } else {
                            board[i][j].setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
                        }

                        if (checkWinner()) {
                            tvStatus.text = "Jogador $currentPlayer venceu!"
                            if (currentPlayer == "X") {
                                scoreX++
                                tvScoreX.text = "Jogador X: $scoreX"
                            } else {
                                scoreO++
                                tvScoreO.text = "Jogador O: $scoreO"
                            }
                            gameActive = false
                        } else if (isBoardFull()) {
                            tvStatus.text = "Empate!"
                            gameActive = false
                        } else {
                            currentPlayer = if (currentPlayer == "X") "O" else "X"
                            tvStatus.text = "Vez do Jogador $currentPlayer"

                            if (currentPlayer == "X") {
                                tvStatus.setTextColor(resources.getColor(android.R.color.holo_blue_dark, null))
                            } else {
                                tvStatus.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
                            }
                        }
                    }
                }
            }
        }

        btnReiniciar.setOnClickListener {
            resetGame()
        }

        btnReiniciarPlacar.setOnClickListener {
            scoreX = 0
            scoreO = 0
            tvScoreX.text = "Jogador X: $scoreX"
            tvScoreO.text = "Jogador O: $scoreO"
        }
    }

    private fun checkWinner(): Boolean {
        val lines = listOf(
            listOf(board[0][0], board[0][1], board[0][2]),
            listOf(board[1][0], board[1][1], board[1][2]),
            listOf(board[2][0], board[2][1], board[2][2]),
            listOf(board[0][0], board[1][0], board[2][0]),
            listOf(board[0][1], board[1][1], board[2][1]),
            listOf(board[0][2], board[1][2], board[2][2]),
            listOf(board[0][0], board[1][1], board[2][2]),
            listOf(board[0][2], board[1][1], board[2][0])
        )

        for (line in lines) {
            if (line[0].text.isNotEmpty() &&
                line[0].text == line[1].text &&
                line[1].text == line[2].text
            ) {
                highlightWinner(line)
                return true
            }
        }

        return false
    }

    private fun highlightWinner(cells: List<TextView>) {
        for (cell in cells) {
            cell.setBackgroundColor(resources.getColor(android.R.color.holo_green_light, null))
        }
    }

    private fun isBoardFull(): Boolean {
        for (row in board) {
            for (button in row) {
                if (button.text.isEmpty()) return false
            }
        }

        return true
    }

    private fun resetGame() {
        for (row in board) {
            for (cell in row) {
                cell.text = ""
                cell.setBackgroundResource(R.drawable.table_cell)
            }
        }

        currentPlayer = "X"
        gameActive = true
        tvStatus.text = "Vez do Jogador X"
        tvStatus.setTextColor(resources.getColor(android.R.color.holo_blue_dark, null))
    }
}
