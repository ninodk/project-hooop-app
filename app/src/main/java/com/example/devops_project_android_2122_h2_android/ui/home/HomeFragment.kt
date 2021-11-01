package com.example.devops_project_android_2122_h2_android.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.databinding.FragmentHomeBinding
import com.example.devops_project_android_2122_h2_android.ui.kunstwerkItem.Kunstwerk_ItemViewModel

class HomeFragment : Fragment() {
    private lateinit var viewModel: Kunstwerk_ItemViewModel
    private lateinit var binding: FragmentHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
         binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_home,
            container,
            false
        )
        setOnClickListeners()

        binding.Categorie1.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_kunstwerkFragment2)
        )
        // Specify the current activity as the lifecycle owner of the binding. This is used so that
        // the binding can observe LiveData updates
        binding.setLifecycleOwner(this)
        return binding.root

    }

    private fun setOnClickListeners() {
        binding.Categorie1.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_kunstwerkFragment2)
        )
    }

}