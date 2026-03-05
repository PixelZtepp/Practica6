package mx.edu.itesca.practica6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SeatSelection : AppCompatActivity() {
    var seatsAvailable = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_seat_selection)

        seatsAvailable = intent.getIntExtra("seats", 0)

        val takenSeat = intent.getIntExtra("seatTaken", -1)

        if (takenSeat != -1) {
            val seat = findViewById<RadioButton?>(takenSeat)
            seat?.isEnabled = false
        }

        val title: TextView = findViewById(R.id.titleSeats)
        var posMovie = -1

        val bundle = intent.extras
        if (bundle != null){
            title.setText(bundle.getString("name"))
            posMovie = bundle.getInt("id")
        }

        val confirm: Button = findViewById(R.id.confirm)

        confirm.setOnClickListener {

            val seat = getSelectedSeat()

            if (seat != null) {

                val seatId = seat.id

                seatsAvailable--

                Catalogo.peliculas[posMovie].seats.add(Cliente("User", "App", seatId))

                val resultIntent = Intent()
                resultIntent.putExtra("seats", seatsAvailable)
                resultIntent.putExtra("seatTaken", seatId)

                setResult(RESULT_OK, resultIntent)
                finish()

            } else {
                Toast.makeText(this, "Select a seat first", Toast.LENGTH_SHORT).show()
            }
        }

        val row1: RadioGroup = findViewById(R.id.row1)
        val row2: RadioGroup = findViewById(R.id.row2)
        val row3: RadioGroup = findViewById(R.id.row3)
        val row4: RadioGroup = findViewById(R.id.row4)

        row1.setOnCheckedChangeListener { group, checkedId->
            if (checkedId > -1){
                row2.clearCheck()
                row3.clearCheck()
                row4.clearCheck()
            }
        }

        row2.setOnCheckedChangeListener { group, checkedId->
            if (checkedId > -1){
                row1.clearCheck()
                row3.clearCheck()
                row4.clearCheck()

                row2.check(checkedId)
            }
        }

        row3.setOnCheckedChangeListener { group, checkedId->
            if (checkedId > -1){
                row1.clearCheck()
                row2.clearCheck()
                row4.clearCheck()

                row3.check(checkedId)
            }
        }

        row4.setOnCheckedChangeListener { group, checkedId->
            if (checkedId > -1){
                row1.clearCheck()
                row2.clearCheck()
                row3.clearCheck()

                row4.check(checkedId)
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun getSelectedSeat(): RadioButton? {

        val row1: RadioGroup = findViewById(R.id.row1)
        val row2: RadioGroup = findViewById(R.id.row2)
        val row3: RadioGroup = findViewById(R.id.row3)
        val row4: RadioGroup = findViewById(R.id.row4)

        val selectedId = when {
            row1.checkedRadioButtonId != -1 -> row1.checkedRadioButtonId
            row2.checkedRadioButtonId != -1 -> row2.checkedRadioButtonId
            row3.checkedRadioButtonId != -1 -> row3.checkedRadioButtonId
            row4.checkedRadioButtonId != -1 -> row4.checkedRadioButtonId
            else -> -1
        }

        return if (selectedId != -1) findViewById(selectedId) else null
    }
}