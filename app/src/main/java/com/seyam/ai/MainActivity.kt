package com.seyam.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "Seyam AI"
        title.textSize = 28f
        title.setTextColor(Color.BLACK)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "তোমার AI সহকারী"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.DKGRAY)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val space = Space(this)
        layout.addView(space, LinearLayout.LayoutParams(1, 40))

        val input = EditText(this)
        input.hint = "এখানে প্রশ্ন লিখুন..."
        layout.addView(input)

        val button = Button(this)
        button.text = "প্রশ্ন করুন"
        layout.addView(button)

        val answer = TextView(this)
        answer.text = "Seyam AI-তে স্বাগতম!"
        answer.textSize = 17f
        answer.setTextColor(Color.BLACK)
        layout.addView(answer)

        button.setOnClickListener {
            val question = input.text.toString().trim()

            answer.text = if (question.isEmpty()) {
                "প্রথমে একটি প্রশ্ন লিখুন।"
            } else {
                "তোমার প্রশ্ন: $question\n\nSeyam AI উত্তর প্রস্তুত করছে..."
            }
        }

        setContentView(layout)
    }
}
