package com.example.myapplication // Your package name

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// Import the Activity from Module 2
// CHANGE THIS to the actual package and name of your app2 activity
import com.google.mediapipe.examples.facelandmarker.MainActivity as FaceActivity
import com.google.mediapipe.examples.handlandmarker.MainActivity as HandActivity
import com.example.depthcamera.MainActivity as DepthActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        NavigationHelper.setupNavigation(this)

        // Setup Button 1 (Example: Runs a local screen)

        val btn1 = findViewById<Button>(R.id.btn_module_1)
        btn1.setOnClickListener {
            // Logic for Module 1 (or show a toast if you don't have a 2nd module yet)
             val intent = Intent(this, HandActivity::class.java)
             startActivity(intent)
        }

        // Setup Button 2 (Runs the Old Project / App2)
        val btn2 = findViewById<Button>(R.id.btn_module_2)
        btn2.setOnClickListener {
            // This launches the activity inside app2
            val intent = Intent(this, FaceActivity::class.java)
            startActivity(intent)
        }

        val btn3 = findViewById<Button>(R.id.btn_module_3)
        btn3.setOnClickListener {
            // This launches the activity inside app2
            val intent = Intent(this, DepthActivity::class.java)
            startActivity(intent)
        }


    }
}