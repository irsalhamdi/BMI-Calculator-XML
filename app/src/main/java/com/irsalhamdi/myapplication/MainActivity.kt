package com.irsalhamdi.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    lateinit var calculateButton: Button
    lateinit var ageEditText: EditText
    lateinit var weightEditText: EditText
    lateinit var resultTextView: TextView
    lateinit var feetText: EditText
    lateinit var inchesText: EditText


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViews()
        setUpButtonOnClickListener()
    }

    fun findViews(){
        calculateButton = findViewById(R.id.btnCalculate)
        ageEditText = findViewById(R.id.etAge)
        weightEditText = findViewById(R.id.etWeight)
        resultTextView = findViewById(R.id.tvResult)
        feetText = findViewById(R.id.etFeet)
        inchesText = findViewById(R.id.etInches)
    }

    fun setUpButtonOnClickListener(){
        calculateButton.setOnClickListener {
            Toast.makeText(this, "Button Clicked", Toast.LENGTH_SHORT).show()

            calculateBMI()
        }
    }

    fun calculateBMI(){
        val weightText = weightEditText.getText().toString()
        val feetText = feetText.getText().toString()
        val inchesText = inchesText.getText().toString()

        val weight = weightText.toInt()
        val feet = feetText.toInt()
        val inches = inchesText.toInt()

        val totalInches = (feet * 12) + inches
        val heightInMeters = totalInches * 0.0254
        val bmi = weight / (heightInMeters * heightInMeters)

        resultTextView.run { text = context.getString(R.string.your_bmi_is_2f).format(bmi) }
    }
}
