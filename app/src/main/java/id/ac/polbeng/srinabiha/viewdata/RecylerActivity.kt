package id.ac.polbeng.srinabiha.viewdata

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import id.ac.polbeng.srinabiha.viewdata.databinding.ActivityRecylerBinding

class RecylerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecylerBinding

    // Deklarasi data
    private val dataBuah = arrayOf(
        "Alpukat",
        "Durian",
        "Jambu Air",
        "Manggis",
        "Strawberry"
    )

    private val dataGambar = arrayOf(
        R.drawable.alpukat,
        R.drawable.durian,
        R.drawable.jambuair,
        R.drawable.manggis,
        R.drawable.strawberry
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecylerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi adapter
        val adapter = BuahAdapter(this, dataBuah, dataGambar)

        // Atur layout manager
        val layoutManager = LinearLayoutManager(this)

        // Pasang adapter dan layout manager ke RecyclerView
        binding.recylerView.layoutManager = layoutManager
        binding.recylerView.adapter = adapter
    }
}
