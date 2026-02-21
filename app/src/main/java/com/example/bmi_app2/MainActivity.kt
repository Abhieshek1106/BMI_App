package com.example.bmi_app2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class  MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val male_btn = findViewById<ImageButton>(R.id.male_btn)
        val female_btn = findViewById<ImageButton>(R.id.female_btn)
        val calc_btn = findViewById<Button>(R.id.calc)
        val age = findViewById<EditText>(R.id.age)
        val ht = findViewById<EditText>(R.id.height)
        val wt = findViewById<EditText>(R.id.weight)
        val malefrag = M_frag.newInstance("M","M")
        val femalefrag = F_frag.newInstance("FM","FM")
        val outintent = Intent(this,Output2::class.java)

        var selectedGender = ""
        male_btn.setOnClickListener {
            selectedGender = "Male"
            outintent.putExtra("GENDER",selectedGender)
            supportFragmentManager.beginTransaction().replace(R.id.avatars,malefrag).commit()
        }

        female_btn.setOnClickListener {
            selectedGender= "Female"
            outintent.putExtra("GENDER",selectedGender)
            supportFragmentManager.beginTransaction().replace(R.id.avatars,femalefrag).commit()
        }

        calc_btn.setOnClickListener {

            val age1 = age.text.toString().toInt()
            val height1 = ht.text.toString().toDouble()
            val weight1 = wt.text.toString().toDouble()
            val scores: Double = (weight1 / (height1*height1))*10000

            outintent.putExtra("AGE", age1)
            outintent.putExtra("HEIGHT", height1)
            outintent.putExtra("WEIGHT", weight1)
            outintent.putExtra("SCORE", scores)
            outintent.putExtra("GENDER", selectedGender)
            startActivity(outintent)
        }
    }
}