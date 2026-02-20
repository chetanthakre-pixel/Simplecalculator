package com.example.simplecalculator

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import net.objecthunter.exp4j.ExpressionBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var inputTxt: TextView
    private lateinit var outputTxt: TextView

    private var expression = ""
    private var lastInputIsOperator = false

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Views
        inputTxt = findViewById(R.id.input_txt)
        outputTxt = findViewById(R.id.output_txt)

        //clear

        val clear= findViewById<ImageButton>(R.id.btn_clear)

        // Numbers
        setNumber(R.id.btn_0, "0")
        setNumber(R.id.btn_1, "1")
        setNumber(R.id.btn_2, "2")
        setNumber(R.id.btn_3, "3")
        setNumber(R.id.btn_4, "4")
        setNumber(R.id.btn_5, "5")
        setNumber(R.id.btn_6, "6")
        setNumber(R.id.btn_7, "7")
        setNumber(R.id.btn_8, "8")
        setNumber(R.id.btn_9, "9")

        // Operators
        setOperator(R.id.btn_plus, "+")
        setOperator(R.id.btn_minus, "-")
        setOperator(R.id.btn_multiplication, "*")
        setOperator(R.id.btn_divide, "/")


        // Dot
        findViewById<ImageButton>(R.id.btn_dot).setOnClickListener {
            if (!expression.endsWith(".")) {
                expression += "."
                updateInput()
                lastInputIsOperator = false
            }
        }
        findViewById<ImageButton>(R.id.btn_start_bracket).setOnClickListener {
            expression += "("
            lastInputIsOperator = false
            updateInput()
        }
        findViewById<ImageButton>(R.id.btn_end_bracket).setOnClickListener {
            expression += ")"
            lastInputIsOperator = false
            updateInput()
        }
        // Equal
        findViewById<ImageButton>(R.id.btn_equal).setOnClickListener {
            calculate()
        }

        // AC
        findViewById<ImageButton>(R.id.btn_ac).setOnClickListener {
            clearAll()
        }

        clear.setOnClickListener {
            if(expression.isNotEmpty()){
                expression=expression.dropLast(1)
            }
            updateInput()
            lastInputIsOperator=expression.lastOrNull()?.let { it in "+-*/" } ?: false
        }
    }


    private fun setNumber(id: Int, value: String) {
        findViewById<ImageButton>(id).setOnClickListener {
            expression += value
            lastInputIsOperator = false
            updateInput()
        }
    }

    private fun setOperator(id: Int, op: String) {
        findViewById<ImageButton>(id).setOnClickListener {
            if (expression.isNotEmpty() && !lastInputIsOperator) {
                expression += op
                lastInputIsOperator = true
                updateInput()
            }
        }
    }

    private fun calculate() {
        try {
            if (expression.isNotEmpty() && !lastInputIsOperator) {
                val expr = ExpressionBuilder(expression).build()
                val result = expr.evaluate()
                outputTxt.text = result.toString()
                expression = result.toString()
                lastInputIsOperator = false
            }
        } catch (e: Exception) {
            outputTxt.text = "Error"
            expression = ""
            lastInputIsOperator = false
        }
    }

    private fun clearAll() {
        expression = ""
        inputTxt.text = "0"
        outputTxt.text = "0"
        lastInputIsOperator = false
    }

    private fun updateInput() {
        inputTxt.text = expression
    }
}
