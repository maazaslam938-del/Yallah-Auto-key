package com.yalla.auto

import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MyKeyboardService : InputMethodService() {

    private var numberText = ""
    private var handler = android.os.Handler()

    override fun onCreateInputView(): View {

        val main = LinearLayout(this)
        main.orientation = LinearLayout.VERTICAL
        main.setPadding(5, 5, 5, 5)

        val title = TextView(this)
        title.text = "YALLA AUTO KEYBOARD"
        title.textSize = 18f
        main.addView(title)

        val rows = listOf(
            "QWERTYUIOP",
            "ASDFGHJKL",
            "ZXCVBNM",
            "1234567890"
        )

        for (row in rows) {
            val line = LinearLayout(this)

            for (char in row) {
                val button = Button(this)
                button.text = char.toString()

                button.setOnClickListener {
                    if (char.isDigit()) {
                        numberText += char
                    } else {
                        currentInputConnection?.commitText(
                            char.toString(), 1
                        )
                    }
                }

                line.addView(
                    button,
                    LinearLayout.LayoutParams(
                        0,
                        55,
                        1f
                    )
                )
            }

            main.addView(line)
        }

        return main
    }
}
