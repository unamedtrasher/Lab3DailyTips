package ru.labs.dailytips

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TipActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val day = intent.getIntExtra(EXTRA_DAY, 0)
        val tip = TipRepository.tips.firstOrNull { it.day == day }
        if (tip == null) {
            finish()
            return
        }

        setScreen(R.layout.activity_tip)
        findViewById<Button>(R.id.back).setOnClickListener { finish() }
        findViewById<TextView>(R.id.day).text = getString(R.string.day, tip.day)
        findViewById<TextView>(R.id.title).setText(tip.title)
        findViewById<TextView>(R.id.instructions).setText(tip.detail)
        findViewById<ImageView>(R.id.example).apply {
            setImageResource(tip.image)
            contentDescription = getString(R.string.example, getString(tip.title))
        }
    }

    companion object {
        const val EXTRA_DAY = "ru.labs.dailytips.DAY"
    }
}
