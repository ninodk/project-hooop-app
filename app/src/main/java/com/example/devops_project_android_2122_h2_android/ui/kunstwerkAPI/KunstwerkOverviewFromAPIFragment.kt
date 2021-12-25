package com.example.devops_project_android_2122_h2_android.ui.kunstwerkAPI

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.databinding.FragmentKunstwerkOverviewFromAPIBinding

class KunstwerkOverviewFromAPIFragment : Fragment() {

    private val viewModel: FromAPIViewModel by lazy {
        val activity = requireNotNull(this.activity)
        ViewModelProvider(this, FromAPIViewModel.Factory(activity.application)).get(FromAPIViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
//        val binding : FragmentKunstwerkOverviewFromAPIBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_kunstwerk_overview_from_a_p_i, container,false)
        val binding : FragmentKunstwerkOverviewFromAPIBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_kunstwerk_overview_from_a_p_i, container,false)

        binding.viewModel = viewModel
        binding.lifecycleOwner = viewLifecycleOwner

        return binding.root
    }
}