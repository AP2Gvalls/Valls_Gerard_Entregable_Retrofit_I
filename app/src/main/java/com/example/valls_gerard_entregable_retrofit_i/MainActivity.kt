package com.example.valls_gerard_entregable_retrofit_i

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.content.Intent

class MainActivity : AppCompatActivity() {

    //vals
    val btn1 = findViewById<Button>(R.id.btnAct1)
    val btn2 = findViewById<Button>(R.id.btnAct1)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btn1.setOnClickListener {
            //boto que portara a..
            val intent = Intent(this, act1::class.java)
            startActivity(intent)
        }
        btn2.setOnClickListener {
            val intent = Intent(this, act2::class.java)
            startActivity(intent)
        }

    }





}