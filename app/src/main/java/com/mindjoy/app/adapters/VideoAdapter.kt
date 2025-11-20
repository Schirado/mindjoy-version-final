package com.mindjoy.app.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.mindjoy.app.R
import com.mindjoy.app.models.TherapyVideo

class VideoAdapter(
    private val videos: List<TherapyVideo>,
    private val onItemClick: (TherapyVideo) -> Unit
) : RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    inner class VideoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumbnailImage: ImageView = itemView.findViewById(R.id.videoThumbnail)
        val titleText: TextView = itemView.findViewById(R.id.videoTitle)
        val descriptionText: TextView = itemView.findViewById(R.id.videoDescription)
        val playIcon: View = itemView.findViewById(R.id.playIcon)

        fun bind(video: TherapyVideo) {
            thumbnailImage.setImageResource(video.thumbnailResId)
            titleText.text = video.title
            descriptionText.text = video.description
            
            itemView.setOnClickListener {
                onItemClick(video)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video, parent, false)
        return VideoViewHolder(view)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        holder.bind(videos[position])
    }

    override fun getItemCount(): Int = videos.size
}
