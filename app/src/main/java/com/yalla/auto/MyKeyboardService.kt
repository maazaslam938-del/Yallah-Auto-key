
package com.yalla.auto

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MyKeyboardService : InputMethodService() {

    override fun onCreateInputView(): View {

        val main = LinearLayout(this)
        main.orientation = LinearLayout.VERTICAL
        main.setPadding(6, 6, 6, 6)
        main.setBackgroundColor(Color.LTGRAY)

        val title = TextView(this)
        title.text = "YALLA KEYBOARD"
        title.textSize = 20f
        title.setTextColor(Color.BLACK)
        title.gravity = android.view.Gravity.CENTER
        main.addView(title)

        val rows = listOf(
            "QWERTYUIOP",
            "ASDFGHJKL",
            "ZXCVBNM",
            "1234567890"
        )

        for (row in rows) {
            val line = LinearLayout(this)
            line.orientation = LinearLayout.HORIZONTAL

            for (char in row) {
                val button = Button(this)
                button.text = char.toString()
                button.textSize = 16f
                button.setTextColor(Color.BLACK)

                button.setOnClickListener {
                    currentInputConnection?.commitText(
                        char.toString(), 1
                    )
                }

                line.addView(
                    button,
                    LinearLayout.LayoutParams(
                        0, 55, 1f
                    )
                )
            }

            main.addView(line)
        }

        return main
    }
}
