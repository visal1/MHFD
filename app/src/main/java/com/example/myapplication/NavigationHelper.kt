package com.example.myapplication // Change package to match the module you paste it into!

import android.app.Activity
import android.content.Intent
import android.widget.Button
import android.widget.Toast

object NavigationHelper {

    // EXACT Class Names (These must match your files exactly)
    private const val CLS_HAND = "com.google.mediapipe.examples.handlandmarker.MainActivity"
    private const val CLS_FACE = "com.google.mediapipe.examples.facelandmarker.MainActivity"
    private const val CLS_DEPTH = "com.example.depthcamera.MainActivity"

    private const val CLS_MAIN = "com.example.myapplication.MainActivity"

    fun setupNavigation(activity: Activity) {
        val btnHand = activity.findViewById<Button>(R.id.nav_btn_hand)
        val btnFace = activity.findViewById<Button>(R.id.nav_btn_face)
        val btnDepth = activity.findViewById<Button>(R.id.nav_btn_depth)

        // Hand Button
        btnHand?.setOnClickListener {
            openModule(activity, CLS_HAND)
        }

        // Face Button
        btnFace?.setOnClickListener {
            openModule(activity, CLS_FACE)
        }

        // Depth Button
        btnDepth?.setOnClickListener {
            openModule(activity, CLS_DEPTH)
        }
    }

    private fun openModule(context: Activity, className: String) {
        // 1. Check if we are already on this screen
        if (context.javaClass.name == className) return

        try {
            // 2. USE REFLECTION (This finds the class string inside the current App)
            val cls = Class.forName(className)
            val intent = Intent(context, cls)

            // 3. Flags to keep navigation smooth
            //intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT

            context.startActivity(intent)

            // Optional: Remove transition animation for "instant" feel
            context.overridePendingTransition(0, 0)

            if (context.javaClass.name != CLS_MAIN) {
                context.finish()
            }


        } catch (e: ClassNotFoundException) {
            // This happens if you haven't added the module dependency in build.gradle
            Toast.makeText(context, "Error: Class not found! Check build.gradle dependencies.", Toast.LENGTH_LONG).show()
            e.printStackTrace()
        }
    }
}