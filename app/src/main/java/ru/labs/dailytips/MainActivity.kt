package ru.labs.dailytips

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setScreen(R.layout.activity_main)
        val columns = resources.getInteger(R.integer.columns)
        val list = findViewById<RecyclerView>(R.id.tips)
        list.layoutManager = GridLayoutManager(this, columns)
        list.adapter = TipAdapter(TipRepository.tips) { day ->
            val intent = Intent(this, TipActivity::class.java)
            intent.putExtra(TipActivity.EXTRA_DAY, day)
            startActivity(intent)
        }
    }
}
