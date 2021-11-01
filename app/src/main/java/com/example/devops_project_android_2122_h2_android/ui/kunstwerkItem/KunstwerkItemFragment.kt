package com.example.devops_project_android_2122_h2_android.ui.kunstwerkItem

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
import com.example.devops_project_android_2122_h2_android.databinding.FragmentProductItemBinding
import com.example.devops_project_android_2122_h2_android.ui.database.KunstwerkData


class Product_Item_Fragment : Fragment() {
    private lateinit var viewModel: Kunstwerk_ItemViewModel
    private lateinit var binding: FragmentProductItemBinding


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_product__item_,
            container,
            false
        )
        // Get the viewmodel
        viewModel = ViewModelProvider(this).get(Kunstwerk_ItemViewModel::class.java)

        binding.kunstwerkViewModel = viewModel

        setOnClickListeners()

        // Specify the current activity as the lifecycle owner of the binding. This is used so that
        // the binding can observe LiveData updates
        binding.setLifecycleOwner(this)
       return binding.root

    }
    private fun setOnClickListeners() {
        binding.menuNav5.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_product_Item_Fragment_to_LoginFragment)
        )
        binding.menuNavMidden.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_product_Item_Fragment_to_kunstwerkFragment2)
        )
        binding.menuNav4.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_product_Item_Fragment_to_kunstwerkToevoegenFragment)
        )
        binding.menuNav1.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_product_Item_Fragment_to_homeFragment)
        )

    }
}