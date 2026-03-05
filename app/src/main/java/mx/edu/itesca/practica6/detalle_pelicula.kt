package mx.edu.itesca.practica6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class detalle_pelicula : AppCompatActivity() {
    var seatsAvailable = 20
    var seatTaken = -1
    lateinit var seatCounter: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pelicula)

        seatCounter = findViewById(R.id.seatLeft)
        seatCounter.text = "Seats left: $seatsAvailable"

        val buyTickets: Button = findViewById(R.id.buyTickets)

        val iv_pelicula_image: ImageView = findViewById(R.id.iv_pelicula_imagen)
        val tv_nombre_pelicula: TextView = findViewById(R.id.tv_nombre_pelicula)
        val tv_pelicula_desc: TextView = findViewById(R.id.tv_pelicula_desc)

        var posMovie = -1

        val bundle=intent.extras
        if (bundle != null){
            iv_pelicula_image.setImageResource(bundle.getInt("header"))
            tv_nombre_pelicula.setText(bundle.getString("titulo"))
            tv_pelicula_desc.setText(bundle.getString("sinopsis"))

            posMovie = bundle.getInt("id")
        }

        buyTickets.setOnClickListener {

            val intent = Intent(this, SeatSelection::class.java)

            intent.putExtra("seats", seatsAvailable)
            intent.putExtra("id", posMovie)

            startActivityForResult(intent, 1)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 1 && resultCode == RESULT_OK) {

            seatsAvailable = data?.getIntExtra("seats", seatsAvailable) ?: seatsAvailable
            seatCounter.text = "Seats left: $seatsAvailable"

            seatTaken = data?.getIntExtra("seatTaken", -1) ?: -1
        }
    }
}