
package com.samiai.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.speech.tts.TextToSpeech
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var chat: TextView
    private lateinit var input: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 24)
            setBackgroundColor(Color.rgb(12, 20, 38))
        }

        val title = TextView(this).apply {
            text = "SAMI AI"
            textSize = 32f
            gravity = Gravity.CENTER
            setTextColor(Color.CYAN)
        }

        val subtitle = TextView(this).apply {
            text = "Your Personal AI Assistant"
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        chat = TextView(this).apply {
            text = "Assalam-o-Alaikum!\nMain Sami AI hoon. Aapka apna assistant."
            textSize = 19f
            setTextColor(Color.WHITE)
            setPadding(12, 35, 12, 35)
        }

        input = EditText(this).apply {
            hint = "Apna sawal likhein..."
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
        }

        val send = Button(this).apply {
            text = "Send Message"
            setOnClickListener {
                val q = input.text.toString().trim()
                if (q.isNotEmpty()) {
                    val a = "Aapka sawal mil gaya. Sami AI jald advanced AI se connect hoga."
                    chat.text = "You: $q\n\nSami AI: $a"
                    tts.speak(a, TextToSpeech.QUEUE_FLUSH, null, "reply")
                    input.text.clear()
                }
            }
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(chat)
        root.addView(input)
        root.addView(send)

        setContentView(root)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale("ur", "PK")
        }
    }

    override fun onDestroy() {
        tts.shutdown()
        super.onDestroy()
    }
}
