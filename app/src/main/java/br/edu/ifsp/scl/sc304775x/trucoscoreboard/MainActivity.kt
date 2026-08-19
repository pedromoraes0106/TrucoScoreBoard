package br.edu.ifsp.scl.sc304775x.trucoscoreboard

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var valorTruco = 1
    private var pontosA = 0
    private var pontosB = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val reiniciar = findViewById<Button>(R.id.reiniciar)
        val buttonPlusOneLeft = findViewById<Button>(R.id.button_plus_one_left)
        val buttonPlusOneRight = findViewById<Button>(R.id.button_plus_one_right)
        val buttonTruco = findViewById<Button>(R.id.button_truco)
        val scoreA = findViewById<TextView>(R.id.scoreA)
        val scoreB = findViewById<TextView>(R.id.scoreB)
        val resultado = findViewById<TextView>(R.id.resultado)

        reiniciar.setOnClickListener {
            resultado.visibility = TextView.GONE
            valorTruco = 1
            pontosB = 0
            pontosA = 0
            scoreB.text = "0"
            scoreA.text = "0"
            buttonPlusOneLeft.text = "+1"
            buttonPlusOneRight.text = "+1"
            buttonPlusOneLeft.isClickable = true
            buttonPlusOneRight.isClickable = true
            buttonTruco.isClickable = true
        }

        buttonTruco.setOnClickListener {
            valorTruco = when (valorTruco) {
                1 -> 3
                3 -> 6
                6 -> 9
                9 -> 12
                12 -> 1
                else -> 1
            }
            buttonPlusOneLeft.text = "+$valorTruco"
            buttonPlusOneRight.text = "+$valorTruco"
        }

        buttonPlusOneLeft.setOnClickListener {
            pontosA += valorTruco

            if (pontosA >= 12){
                pontosA = 12
                scoreA.text = "12"
                resultado.text = "EQUIPE A VENCEU 🏆"

                resultado.visibility = TextView.VISIBLE
                buttonPlusOneLeft.isClickable = false
                buttonPlusOneRight.isClickable = false
                buttonTruco.isClickable = false
            } else if (pontosA == 11) {
                scoreA.text = "11"
                resultado.text = "EQUIPE A ESTÁ NA MÃO DE 11 ⚠️"
                resultado.visibility = TextView.VISIBLE

                valorTruco = 1
                buttonPlusOneLeft.text = "+1"
                buttonPlusOneRight.text = "+1"
            } else{
                resultado.visibility = TextView.GONE

                scoreA.text = pontosA.toString()

                valorTruco = 1
                buttonPlusOneLeft.text = "+$valorTruco"
                buttonPlusOneRight.text = "+$valorTruco"
            }


        }

        buttonPlusOneRight.setOnClickListener {
            pontosB += valorTruco

            if (pontosB >= 12){
                pontosB = 12
                scoreB.text = "12"
                resultado.text = "EQUIPE B VENCEU 🏆"

                resultado.visibility = TextView.VISIBLE
                buttonPlusOneLeft.isClickable = false
                buttonPlusOneRight.isClickable = false
                buttonTruco.isClickable = false
            } else if (pontosB == 11) {
                scoreB.text = "11"
                resultado.text = "EQUIPE B ESTÁ NA MÃO DE 11 ⚠️"
                resultado.visibility = TextView.VISIBLE

                valorTruco = 1
                buttonPlusOneLeft.text = "+1"
                buttonPlusOneRight.text = "+1"
            } else {
                resultado.visibility = TextView.GONE

                scoreB.text = pontosB.toString()

                valorTruco = 1
                buttonPlusOneLeft.text = "+$valorTruco"
                buttonPlusOneRight.text = "+$valorTruco"
            }
        }
    }
}