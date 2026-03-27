package com.example.myassaignment

import android.icu.util.Output
import android.os.Bundle
import android.renderscript.ScriptGroup
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var txtInput: EditText
    lateinit var txtOutput: TextView
    lateinit var btnShow: Button
    lateinit var btnClear: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtInput = findViewById(R.id.txtInput)
        txtOutput = findViewById(R.id.txtOutput)
        btnShow = findViewById(R.id.btnShow)
        btnClear = findViewById(R.id.btnClear)

        btnShow.setOnClickListener {
            val time = txtInput.text.toString().trim().lowercase()
            Log.d("Social Sparks", "User Input: $time")

            if (time.isEmpty()) {

            } else if (time.contains("morning")) {
                txtOutput.setText("Send a 'Good morning massage and wish your loved ones and wonderfll day!.")

            } else if (time.contains("day")) {
                txtOutput.setText("Send a massage asking your friends how their day is going")

            } else if (time.contains("Afternoon")) {
                txtOutput.setText("call someoene who you havent been in cantact with in a while")

            } else if (time.contains("Past noon")) {
                txtOutput.setText("ask your collegues how they are holding up with their workload and share motivation with the")

            } else if (time.contains("Evening")) {
                txtOutput.setText("Take 5 minutes of your evening and call you spouse to catch up about their")

            } else if (time.contains("Midnight")) {
                txtOutput.setText("check on the people you know with new born babbies")

                Log.d("Social Spark", "Displaying suggestion :${txtOutput.text}")

            }
            //

            btnClear.setOnClickListener {
                txtInput.text.clear()
                txtOutput.text=""


            }




            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}