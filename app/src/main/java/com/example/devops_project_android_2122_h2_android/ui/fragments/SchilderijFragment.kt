package com.example.devops_project_android_2122_h2_android.ui.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.ui.SchilderijRecycleViewAdapter

class SchilderijFragment : Fragment() {

    private var titelLijst = mutableListOf<String>()
    private var beschrijvingLijst = mutableListOf<String>()
    private var AfbeeldingLijst = mutableListOf<Int>()

    companion object {
        fun newInstance() = schilderijen_toon()
    }

    private lateinit var viewModel: SchilderijenToonViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.schilderijen_toon_fragment, container, false)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {

//        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(SchilderijenToonViewModel::class.java)
        postToList()
        var schilderijen = view?.findViewById(R.id.schilderijen_recyclerView) as RecyclerView
        schilderijen.layoutManager = LinearLayoutManager(activity)
        schilderijen.adapter =
            SchilderijRecycleViewAdapter(titelLijst, beschrijvingLijst, AfbeeldingLijst)
    }

    private fun addToList(title: String, beschrijving: String, image: Int) {
        titelLijst.add(title)
        beschrijvingLijst.add(beschrijving)
        AfbeeldingLijst.add(image)
    }

    private fun postToList() {
        for (i in 1..25)
            addToList("Title $i", "Beschrijving $i", R.mipmap.ic_launcher_round)
    }


}