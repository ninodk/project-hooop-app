package com.example.devops_project_android_2122_h2_android

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private var titelLijst = mutableListOf<String>()
    private var beschrijvingLijst = mutableListOf<String>()
    private var AfbeeldingLijst = mutableListOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        postToList()

        val schilderijen: RecyclerView = findViewById(R.id.schilderijen_recyclerView)
        schilderijen.layoutManager = LinearLayoutManager(this)
        schilderijen.adapter = SchilderijRecycleViewAdapter(titelLijst, beschrijvingLijst, AfbeeldingLijst)
    }

    private fun addToList(title: String, beschrijving: String, image: Int){
        titelLijst.add(title)
        beschrijvingLijst.add(beschrijving)
        AfbeeldingLijst.add(image)
    }

    private fun postToList(){
        for (i in 1..25)
            addToList("Title $i", "Beschrijving $i", R.mipmap.ic_launcher_round)
    }
}