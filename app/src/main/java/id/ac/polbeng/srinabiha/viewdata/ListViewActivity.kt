package id.ac.polbeng.srinabiha.viewdata

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.srinabiha.viewdata.databinding.ActivityListViewBinding
import java.util.Arrays

class ListViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dataArray: Array<String> = resources.getStringArray(R.array.jurusan)
        Arrays.sort(dataArray)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            dataArray
        )

        binding.listView.adapter = adapter
    }
}
