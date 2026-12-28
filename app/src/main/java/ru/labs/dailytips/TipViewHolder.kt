package ru.labs.dailytips

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    private val day = view.findViewById<TextView>(R.id.day)
    private val title = view.findViewById<TextView>(R.id.title)
    private val summary = view.findViewById<TextView>(R.id.summary)
    private val preview = view.findViewById<ImageView>(R.id.preview)

    fun bind(tip: Tip, onOpen: (Int) -> Unit) {
        day.text = itemView.context.getString(R.string.day, tip.day)
        title.setText(tip.title)
        summary.setText(tip.summary)
        preview.setImageResource(tip.image)
        itemView.setOnClickListener { onOpen(tip.day) }
    }
}
