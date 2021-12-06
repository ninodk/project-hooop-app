package com.example.devops_project_android_2122_h2_android.ui.recycleView

import android.annotation.SuppressLint
import android.provider.Settings.Global.getString
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.databinding.ListItemKunstBinding
import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData


class KunstwerkenRecycleViewAdapter(val clickListener: KunstwerkRecycleviewListener) :
    ListAdapter<KunstwerkData,
            KunstwerkenRecycleViewAdapter.ViewHolder>(KunstwerkDiffCallback()) {

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
//        val item = getItem(position)
//        holder.bind(item)

        holder.bind(getItem(position)!!, clickListener)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder.from(parent)
    }

    class ViewHolder private constructor(val binding: ListItemKunstBinding) :
        RecyclerView.ViewHolder(binding.root) {

        @SuppressLint("SetTextI18n")
        fun bind(item: KunstwerkData, clickListener: KunstwerkRecycleviewListener) {
            binding.kunstwerk = item
            binding.kunstTitel.text = item.titelKunstwerk
//            binding.kunstPrijs.text = getString(R.string.euro, item.prijs.toString())
            binding.kunstPrijs.setText("€" + item.prijs.toString())
            binding.qualityImage.setImageResource(R.drawable.logo)
            binding.clickListener = clickListener
        }
        companion object{
            fun from (parent:ViewGroup):ViewHolder{
                val layoutInflater = LayoutInflater.from(parent.context)
                val binding = ListItemKunstBinding.inflate(layoutInflater, parent, false)
                return ViewHolder(binding)
            }
        }
    }
}

class KunstwerkDiffCallback : DiffUtil.ItemCallback<KunstwerkData>() {
    override fun areItemsTheSame(oldItem: KunstwerkData, newItem: KunstwerkData): Boolean {
        return oldItem.kunstwerkId == newItem.kunstwerkId
    }

    override fun areContentsTheSame(oldItem: KunstwerkData, newItem: KunstwerkData): Boolean {
        return oldItem == newItem
        //works perfectly because it's a dataclass.
    }
}

class KunstwerkRecycleviewListener(val clickListener: (kunstwerkId: Long) -> Unit) {
    fun onClick(kunstwerk: KunstwerkData) = clickListener(kunstwerk.kunstwerkId)
}