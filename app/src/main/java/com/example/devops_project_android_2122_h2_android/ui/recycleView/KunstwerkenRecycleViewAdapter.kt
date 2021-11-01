package com.example.devops_project_android_2122_h2_android.ui.recycleView

import android.text.Layout
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.devops_project_android_2122_h2_android.databinding.ItemKunstwerkenApiBinding
import com.example.devops_project_android_2122_h2_android.ui.network.ArtworkProperty


class KunstwerkenRecycleViewAdapter : ListAdapter<ArtworkProperty, KunstwerkenRecycleViewAdapter.ArtworkPropertyViewHolder>(DiffCallback) {
    class ArtworkPropertyViewHolder(private var binding:ItemKunstwerkenApiBinding) : RecyclerView.ViewHolder(binding.root){
        fun bind(artworkProperty: ArtworkProperty){
            binding.viewmodel = artworkProperty
            binding.executePendingBindings()
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<ArtworkProperty>(){
        override fun areItemsTheSame(oldItem: ArtworkProperty, newItem: ArtworkProperty): Boolean {
            return oldItem === newItem
        }

        override fun areContentsTheSame(
            oldItem: ArtworkProperty,
            newItem: ArtworkProperty
        ): Boolean {
            return oldItem.kunstwerkId == newItem.kunstwerkId
        }

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): KunstwerkenRecycleViewAdapter.ArtworkPropertyViewHolder {
    return ArtworkPropertyViewHolder(ItemKunstwerkenApiBinding.inflate(LayoutInflater.from(parent.context)))
        }

    override fun onBindViewHolder(
        holder: KunstwerkenRecycleViewAdapter.ArtworkPropertyViewHolder,
        position: Int
    ) {
        val artworkProperty = getItem(position)
        holder.bind(artworkProperty)
    }

}
