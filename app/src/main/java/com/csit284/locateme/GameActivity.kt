package com.csit284.locateme

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class GameActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var timerTextView: TextView
    private lateinit var guessEditText: EditText
    private lateinit var guessButton: Button

    private lateinit var imageList: List<ImageItem>//ArrayList
    private var currentRound = 0
    private val totalRounds = 10
    private var totalScore = 0
    private var roundStartTime = 0L

    private lateinit var countDownTimer: CountDownTimer
    private var timeLeftInMillis: Long = 15000 // 15 seconds for each round

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.sample_act)// I forgot to make a xml layout for this, that is why I just used the existing

        imageView = findViewById(R.id.game_image)
        timerTextView = findViewById(R.id.textViewTimer)
        guessEditText = findViewById(R.id.image_guesser)
        guessButton = findViewById(R.id.guess_Btn)

        imageList = listOf(
            ImageItem(R.drawable.library, "Library"),//1
            ImageItem(R.drawable.rtl, "Rtl"),//2
            ImageItem(R.drawable.rtl2, "Rtl"),//3
            ImageItem(R.drawable.rtl3, "Rtl"),//4
            ImageItem(R.drawable.gle, "Gle"),//5
            ImageItem(R.drawable.gle2, "Gle"),//6
            ImageItem(R.drawable.sal, "Sal"),//7
            ImageItem(R.drawable.ngebldg, "Nge"),//8
            ImageItem(R.drawable.nge2, "Nge"),//9
            ImageItem(R.drawable.gymbldg, "Gym")//10

        ).shuffled()

        startRound()

        guessButton.setOnClickListener {
            checkAnswer()
        }
    /*
        val backBtn = findViewById<ImageButton>(R.id.image_backBtn)
        backBtn.setOnClickListener {
            val intent = Intent(this, Dashboard::class.java)
            startActivity(intent)
        }

        */
        val prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)
        if (prefs.getBoolean("music_enabled", true)) {
            MusicManager.start(this)
        }
    }

    private fun startRound() {
        if (currentRound >= totalRounds) {
            val intent = Intent(this, GameOverActivity::class.java)
            intent.putExtra("finalScore", totalScore)
            startActivity(intent)
            finish()
            return
        }

        guessEditText.setText("")

        val currentImage = if (imageList.isNotEmpty()) {
            imageList[currentRound % imageList.size]
        } else {
            // If no image, set a placeholder
            ImageItem(R.drawable.locateme, "Unknown")
        }
        imageView.setImageResource(currentImage.imageResId)

        startTimer()
    }

    private fun startTimer() {
        timeLeftInMillis = 15000
        roundStartTime = System.currentTimeMillis()

        countDownTimer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = (millisUntilFinished / 1000).toInt()
                timerTextView.text = "Time: $seconds"
            }

            override fun onFinish() {
                timerTextView.text = "Time's up!"
                Toast.makeText(this@GameActivity, "Correct answer: ${imageList[currentRound].name}", Toast.LENGTH_SHORT).show()
                currentRound++ // to next round
                startRound()
            }
        }.start()
    }

    private fun checkAnswer() {
        countDownTimer.cancel()
        val guess = guessEditText.text.toString().trim()
        val correctAnswer = imageList[currentRound].name

        if (guess.equals(correctAnswer, ignoreCase = true)) {
            val timeTaken = System.currentTimeMillis() - roundStartTime
            val points = ((15000 - timeTaken).coerceAtLeast(0) / 10).toInt()
            totalScore += points
            Toast.makeText(this, "Correct! +$points pts", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Wrong! Correct answer: $correctAnswer", Toast.LENGTH_SHORT).show()
        }

        currentRound++ // next round
        Log.d("GameActivity", "Round $currentRound of $totalRounds")
        startRound() // Start the next round
    }

    override fun onPause() {
        super.onPause()
        MusicManager.stop()
    }

    override fun onResume() {
        super.onResume()
        val prefs = getSharedPreferences("settings", Context.MODE_PRIVATE)
        if (prefs.getBoolean("music_enabled", true)) {
            MusicManager.start(this)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer.cancel()
    }

}
