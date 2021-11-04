package com.example.devops_project_android_2122_h2_android.ui.fragments

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.devops_project_android_2122_h2_android.R

class KunstwerkenRecycleViewAdapter(private var titles: List<String>, private var beschrijvingen: List<String>, private var afbeeldingen: List<Int>):
    RecyclerView.Adapter<KunstwerkenRecycleViewAdapter.ViewHolder>(){
    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){
        val itemTitle: TextView = itemView.findViewById(R.id.titel_textView)
        val itemBeschrijving: TextView = itemView.findViewById(R.id.beschrijving_textView)
        val itemPicture: ImageView = itemView.findViewById(R.id.Afbeelding_ImageView)

        init {
            itemView.setOnClickListener{v : View ->
                val position: Int = adapterPosition
                Toast.makeText(v.context,"Geklikt op item # ${position + 1}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.kunstwerk_tonen,parent,false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemTitle.text = titles[position]
        holder.itemBeschrijving.text = beschrijvingen[position]
        holder.itemPicture.setImageResource(afbeeldingen[position])
    }

    override fun getItemCount(): Int {
        return titles.size
    }
}
