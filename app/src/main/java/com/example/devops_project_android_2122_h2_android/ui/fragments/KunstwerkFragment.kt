package com.example.devops_project_android_2122_h2_android.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.ui.KunstwerkenRecycleViewAdapter

class KunstwerkFragment : Fragment() {

    private var titelLijst = mutableListOf<String>()
    private var beschrijvingLijst = mutableListOf<String>()
    private var AfbeeldingLijst = mutableListOf<Int>()

    companion object {
        fun newInstance() = KunstwerkFragment()
    }

    private lateinit var viewModel: KunstwerkToonViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.kunstwerken_toon_fragment, container, false)
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {

        super.onActivityCreated(savedInstanceState)
        viewModel = ViewModelProvider(this).get(KunstwerkToonViewModel::class.java)
        postToList()
        var schilderijen = view?.findViewById(R.id.schilderijen_recyclerView) as RecyclerView
        schilderijen.layoutManager = LinearLayoutManager(activity)
        schilderijen.adapter =
            KunstwerkenRecycleViewAdapter(titelLijst, beschrijvingLijst, AfbeeldingLijst)
    }

    private fun addToList(title: String, beschrijving: String, image: Int) {
        titelLijst.add(title)
        beschrijvingLijst.add(beschrijving)
        AfbeeldingLijst.add(image)
    }

    private fun postToList() {
        for (i in 1..25)
            addToList("Title $i", "Prijs $i", R.mipmap.ic_launcher_round)
    }


}