package id.ac.polbeng.srinabiha.viewdata

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import id.ac.polbeng.srinabiha.viewdata.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol untuk menampilkan ListView
        binding.btnViewList.setOnClickListener {
            startActivity(
                Intent(this, ListViewActivity::class.java)
            )
        }

        // Tombol untuk menampilkan RecyclerView
        binding.btnRecylerView.setOnClickListener {
            startActivity(
                Intent(this, RecylerActivity::class.java)
            )
        }
    }
}
