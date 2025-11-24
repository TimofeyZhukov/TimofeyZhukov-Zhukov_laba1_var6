package com.example.laba1_zhukov

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private lateinit var deg1Field: EditText
    private lateinit var deg2Field: EditText
    private lateinit var btn: Button
    private lateinit var out: TextView

    private val task = PolynomialTask()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        deg1Field = findViewById(R.id.editTextDegree1)
        deg2Field = findViewById(R.id.editTextDegree2)
        btn = findViewById(R.id.button)
        out = findViewById(R.id.ourTextView)

        btn.setOnClickListener { onButtonClick(it) }
    }

    @SuppressLint("SetTextI18n")
    fun onButtonClick(view: View) {
        val d1 = deg1Field.text.toString().toIntOrNull() ?: 0
        val d2 = deg2Field.text.toString().toIntOrNull() ?: 0

        val p1 = task.generatePolynomial(d1)
        val p2 = task.generatePolynomial(d2)
        val sum = task.sumPolynomials(p1, p2)

        out.text = "Первый: ${task.formatPolynomial(p1)}\n\n" +
                "Второй: ${task.formatPolynomial(p2)}\n\n" +
                "Сумма: ${task.formatPolynomial(sum)}"
    }
}