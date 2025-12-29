package com.example.quizapp

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quizapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val questions = arrayOf("Which planet is known as the Red Planet?","What is the capital city of Japan?","What is the largest mammal on Earth?")
    private val options= arrayOf(arrayOf("Earth","Mars","Venus"), arrayOf("Seoul","Tokyo","Beijing"),
        arrayOf(" Elephant","Giraffe","Blue Whale")
    )
    private val correctans= arrayOf(1,1,2)
    private var currentquestionindex=0
    private var score=0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        displayQuestion()
        binding.opt1button.setOnClickListener{
            checkAnswer(0)
        }
        binding.opt2button.setOnClickListener{
            checkAnswer(1)
        }
        binding.opt3button.setOnClickListener{
            checkAnswer(2)
        }
        binding.Restartbutton.setOnClickListener{
            restartQuiz()
        }
    }
    private fun correctButtonColors(buttonIndex: Int){
        when(buttonIndex){
            0-> binding.opt1button.setBackgroundColor(Color.GREEN)
            1-> binding.opt2button.setBackgroundColor(Color.GREEN)
            2-> binding.opt3button.setBackgroundColor(Color.GREEN)
        }
    }
    private fun wrongButtonColors(buttonIndex: Int){
        when(buttonIndex){
            0-> binding.opt1button.setBackgroundColor(Color.RED)
            1-> binding.opt2button.setBackgroundColor(Color.RED)
            2-> binding.opt3button.setBackgroundColor(Color.RED)
        }
    }
    private fun resetButtonColors(){
        binding.opt1button.setBackgroundColor(Color.rgb(50,59,96))
        binding.opt2button.setBackgroundColor(Color.rgb(50,59,96))
        binding.opt3button.setBackgroundColor(Color.rgb(50,59,96))
    }
    private fun showResults(){
        Toast.makeText(this,"Your Score: $score out of ${questions.size}",Toast.LENGTH_LONG).show()
        binding.Restartbutton.isEnabled=true
    }
    private fun displayQuestion(){
        binding.questionText.text=questions[currentquestionindex]
        binding.opt1button.text=options[currentquestionindex][0]
        binding.opt2button.text=options[currentquestionindex][1]
        binding.opt3button.text=options[currentquestionindex][2]
        resetButtonColors()
    }
   private fun checkAnswer(selectedAnswerIndex:Int){
       val correctAnswerIndex=correctans[currentquestionindex]
       if(selectedAnswerIndex==correctAnswerIndex){
           score++
           correctButtonColors(selectedAnswerIndex)
       }
       else{
           wrongButtonColors(selectedAnswerIndex)
           correctButtonColors(correctAnswerIndex)
       }
       if(currentquestionindex<questions.size-1){
           currentquestionindex++
           binding.questionText.postDelayed({displayQuestion()},1000)
       }
       else{
           showResults()
       }
   }
    private fun restartQuiz(){
        currentquestionindex=0
        score=0
        displayQuestion()
        binding.Restartbutton.isEnabled=false
    }

}