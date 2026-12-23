package com.example.missionimpossible

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this)
        page.orientation = LinearLayout.VERTICAL
        page.gravity = Gravity.CENTER
        page.setPadding(30, 30, 30, 30)
        page.setBackgroundColor(Color.rgb(20, 30, 55))

        val titre = TextView(this)
        titre.text = "MISSION IMPOSSIBLE"
        titre.textSize = 30f
        titre.setTextColor(Color.WHITE)
        titre.gravity = Gravity.CENTER

        val message = TextView(this)
        message.text = "\nPrêts pour votre mission ?\n\nChoisissez votre profil pour commencer !"
        message.textSize = 20f
        message.setTextColor(Color.WHITE)
        message.gravity = Gravity.CENTER

        page.addView(titre)
        page.addView(message)

        setContentView(page)
    }
}
