package com.mindjoy.app.activities

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.mindjoy.app.R
import com.mindjoy.app.adapters.PictogramAdapter
import com.mindjoy.app.models.Pictogram

class PictogramsActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PictogramAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pictograms)

        findViewById<Button>(R.id.backButton).setOnClickListener {
            finish()
        }

        recyclerView = findViewById(R.id.pictogramsRecyclerView)
        recyclerView.layoutManager = GridLayoutManager(this, 3) // 3 columnas

        loadPictograms()
    }

    private fun loadPictograms() {
        val pictograms = listOf(
            Pictogram("Borrador", R.drawable.borrador),
            Pictogram("Agua", R.drawable.agua),
            Pictogram("Baño", R.drawable.bano),
            Pictogram("Juegos", R.drawable.juegos),
            Pictogram("Lápiz", R.drawable.lapiz),
            Pictogram("Lápices De Colores", R.drawable.lapices_colores),
            Pictogram("Manzana", R.drawable.manzana),
            Pictogram("Limpieza", R.drawable.limpeza),
            Pictogram("Mochila", R.drawable.mochila)
        )

        adapter = PictogramAdapter(pictograms) { pictogram ->
            showPictogramDialog(pictogram)
        }

        recyclerView.adapter = adapter
    }

    private fun showPictogramDialog(pictogram: Pictogram) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_pictogram, null)
        val imageView = dialogView.findViewById<ImageView>(R.id.modalImage)
        val titleView = dialogView.findViewById<TextView>(R.id.modalTitle)

        imageView.setImageResource(pictogram.imageResId)
        titleView.text = pictogram.name

        MaterialAlertDialogBuilder(this)
            .setView(dialogView)
            .show()
    }
}
