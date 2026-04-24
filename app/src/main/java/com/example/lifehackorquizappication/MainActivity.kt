package com.example.lifehackorquizappication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lifehackorquizappication.ui.theme.LifeHackOrQuizAppicationTheme


class MainActivity : ComponentActivity() {
    // Questions (Life Hacks vs Myths)
    // Adapted from Kotlin programming language(2025)Arrays
    //Available at:https://kotlinlang.org/docs/arrays.html#create-arrays
    //Date Accessed:24 May 2025
    private val questions = arrayOf(
        "Putting your phone in rice fixes water damage.",
        "Turning off unused apps saves battery life.",
        "Drinking water helps improve concentration.",
        "Charging your phone overnight damages the battery.",
        "Using dark mode saves battery on OLED screens."
    )

    // If True = Real Hack,If False = Myth
    private val answers = booleanArrayOf(
        false, // rice myth
        false, // apps myth
        true,  // water hack
        false, // charging myth
        true   // dark mode hack
    )

    // Explanations for the review of final results
    private val explanations = arrayOf(
        "Rice does not properly fix water damage.",
        "Closing apps can actually use more battery.",
        "Water helps brain function and focus.",
        "Modern phones stop charging automatically.",
        "OLED screens save power in dark mode."
    )

    private var currentQuestion = 0
    private var score = 0
    private val reviewList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        showWelcomeScreen()
    }


        // WELCOME SCREEN
/*This is the welcome screen where the user will see a welcome
message, a short description of the app and the title of the app

 */
        //Adapted from slideshare(n.d)Android Kotlin-Layout.pptx
        //Available at: https://share.google/9yAceDXX6f1g7kheY
        //Date Accessed:24 May 2025
private fun showWelcomeScreen() {
//Adapted From:Stack Overview(2018)How to create a button in Kotlin that opens a new activity (Android Studio)
//Available at:https://stackoverflow.com/questions/45108239/how-to-create-a-button-in-kotlin-that-opens-a-new-activity-android-studio
//Date Accessed:24 May 2025
            setContentView(R.layout.activity_welcome)

            val startButton = findViewById<Button>(R.id.startButton)

            startButton.setOnClickListener {
                currentQuestion = 0
                score = 0
                reviewList.clear()
                showQuestionScreen()
            }
        }

        //QUESTION SCREEN
/*This is the questions screen where the user with be asked questions on the
 Quiz.
 */
        private fun showQuestionScreen() {
            setContentView(R.layout.activity_question)

/*Declaring variable I will be using for my for the questions screen because
I cannot use variable I have not declared*/

        //Adapted from Geeks for geeks(2025)Kotlin Variables
        //Available at:https://www.geeksforgeeks.org/kotlin/kotlin-variables
        //Date Accessed:24 May 2025

            val questionText = findViewById<TextView>(R.id.questionText)
            val feedbackText = findViewById<TextView>(R.id.feedbackText)
            val hackButton = findViewById<Button>(R.id.trueButton)
            val mythButton = findViewById<Button>(R.id.falseButton)
            val nextButton = findViewById<Button>(R.id.nextButton)

            questionText.text = questions[currentQuestion]
            feedbackText.text = ""
            nextButton.isEnabled = false

            var answered = false

//Adapted From:Stack Overview(2018)How to create a button in Kotlin that opens a new activity (Android Studio)
//Available at:https://stackoverflow.com/questions/45108239/how-to-create-a-button-in-kotlin-that-opens-a-new-activity-android-studio
//Date Accessed:24 May 2025

            hackButton.setOnClickListener {
                if (!answered) {
                    checkAnswer(true, feedbackText)
                    answered = true
                    hackButton.isEnabled = false
                    mythButton.isEnabled = false
                    nextButton.isEnabled = true
                }
            }

//Adapted From:Stack Overview(2018)How to create a button in Kotlin that opens a new activity (Android Studio)
//Available at:https://stackoverflow.com/questions/45108239/how-to-create-a-button-in-kotlin-that-opens-a-new-activity-android-studio
//Date Accessed:24 May 2025

            mythButton.setOnClickListener {
                if (!answered) {
                    checkAnswer(false, feedbackText)
                    answered = true
                    hackButton.isEnabled = false
                    mythButton.isEnabled = false
                    nextButton.isEnabled = true
                }
            }

//Adapted From:Stack Overview(2018)How to create a button in Kotlin that opens a new activity (Android Studio)
//Available at:https://stackoverflow.com/questions/45108239/how-to-create-a-button-in-kotlin-that-opens-a-new-activity-android-studio
//Date Accessed:24 May 2025

            nextButton.setOnClickListener {
                currentQuestion++
                if (currentQuestion < questions.size) {
                    showQuestionScreen()
                } else {
                    showScoreScreen()
                }
            }
        }

        //CHECK ANSWER
        private fun checkAnswer(userAnswer: Boolean, feedbackText: TextView) {
            val correct = answers[currentQuestion]

            //Adapted From:Programiz(n.d)Kotlin if Expression
            //Available at:https://www.programiz.com/kotlin-programming/if-expression
            //Date Accessed:24 May 2025

            if (userAnswer == correct) {
                feedbackText.text = "Correct! That's a real life hack!"
                score++
                reviewList.add("${currentQuestion + 1}. Correct\n${questions[currentQuestion]}\n${explanations[currentQuestion]}")
            } else {
                feedbackText.text = "Incorrect! That's an myth."
                reviewList.add("${currentQuestion + 1}. Incorrect\n${questions[currentQuestion]}\n${explanations[currentQuestion]}")
            }
        }

        //SCORE SCREEN
        private fun showScoreScreen() {
            setContentView(R.layout.activity_score)

/* Declaring variable i will be using for mmy Score screen which will display
the Final score and final feedback.
 */
            //Adapted from Geeks for geeks(2025)Kotlin Variables
            //Available at:https://www.geeksforgeeks.org/kotlin/kotlin-variables
            //Date Accessed:24 May 2025

            val scoreText = findViewById<TextView>(R.id.scoreText)
            val finalFeedback = findViewById<TextView>(R.id.finalFeedback)
            val reviewButton = findViewById<Button>(R.id.reviewButton)
            val exitButton = findViewById<Button>(R.id.exitButton)

            scoreText.text = "Score: $score / ${questions.size}"

            finalFeedback.text = when {
                score >= 4 -> "Excellent! "
                score >= 2 -> "Nice job! "
                else -> "You failed try again next time "
            }

//Adapted From:Stack Overview(2018)How to create a button in Kotlin that opens a new activity (Android Studio)
//Available at:https://stackoverflow.com/questions/45108239/how-to-create-a-button-in-kotlin-that-opens-a-new-activity-android-studio
//Date Accessed:24 May 2025

            reviewButton.setOnClickListener {
                val reviewText = reviewList.joinToString("\n\n")
                Toast.makeText(this, reviewText, Toast.LENGTH_LONG).show()
            }

//Adapted From:Stack Overview(2018)How to create a button in Kotlin that opens a new activity (Android Studio)
//Available at:https://stackoverflow.com/questions/45108239/how-to-create-a-button-in-kotlin-that-opens-a-new-activity-android-studio
//Date Accessed:24 May 2025

            exitButton.setOnClickListener {
                finish()
            }
        }
    }

