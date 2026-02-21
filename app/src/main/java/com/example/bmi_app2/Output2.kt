package com.example.bmi_app2

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.content.ContextCompat


class Output2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "SetTextI18n", "DefaultLocale")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_output2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val score = findViewById<TextView>(R.id.score1)
        val gen = findViewById<TextView>(R.id.gender1)
        val lev = findViewById<TextView>(R.id.level1)
        val tvage = findViewById<TextView>(R.id.age1)
        val tvht = findViewById<TextView>(R.id.height1)
        val tvwt = findViewById<TextView>(R.id.weight1)

        val age = intent.getIntExtra("AGE", 0)
        val height = intent.getDoubleExtra("HEIGHT", 0.0)
        val weight = intent.getDoubleExtra("WEIGHT", 0.0)
        val status = intent.getStringExtra("STATUS")
        val gender = intent.getStringExtra("GENDER")

        tvage.text = "Age: $age"
        tvht.text = "Height: $height"
        tvwt.text = "Weight: $weight"
        gen.text = "Gender : $gender"

        val sc = intent.getDoubleExtra("SCORE", 0.0)
        score.text = String.format("%.2f", sc)

        val result = when {
            sc < 18.5 -> {score.setTextColor(ContextCompat.getColor(this, R.color.bmi_underweight))
                lev.text = "Under weight"
                lev.setTextColor(ContextCompat.getColor(this, R.color.bmi_underweight))
            }
            sc in 18.5 .. 24.9 -> { score.setTextColor(ContextCompat.getColor(this, R.color.bmi_normal))
                lev.text = "Normal weight"
                lev.setTextColor(ContextCompat.getColor(this, R.color.bmi_normal))
            }

            sc in 25.0 .. 29.9 ->  {score.setTextColor(ContextCompat.getColor(this, R.color.bmi_overweight))
                lev.text = "Over weight"
                lev.setTextColor(ContextCompat.getColor(this, R.color.bmi_overweight))
            }
            else -> { score.setTextColor(ContextCompat.getColor(this, R.color.bmi_obese))
                lev.text = "Obese"
                lev.setTextColor(ContextCompat.getColor(this, R.color.bmi_obese))
            }
        }
    }
}