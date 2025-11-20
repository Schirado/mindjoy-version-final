package com.mindjoy.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mindjoy.app.R
import com.mindjoy.app.models.Pictogram

class PictogramAdapter(
    private val pictograms: List<Pictogram>,
    private val onItemClick: (Pictogram) -> Unit
) : RecyclerView.Adapter<PictogramAdapter.PictogramViewHolder>() {

    inner class PictogramViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.pictogramImage)
        val nameText: TextView = itemView.findViewById(R.id.pictogramName)

        fun bind(pictogram: Pictogram) {
            imageView.setImageResource(pictogram.imageResId)
            nameText.text = pictogram.name
            
            itemView.setOnClickListener {
                onItemClick(pictogram)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PictogramViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pictogram, parent, false)
        return PictogramViewHolder(view)
    }

    override fun onBindViewHolder(holder: PictogramViewHolder, position: Int) {
        holder.bind(pictograms[position])
    }

    override fun getItemCount(): Int = pictograms.size
}
