package com.example.devops_project_android_2122_h2_android.ui.kunstwerkItem

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.databinding.FragmentProductItemBinding



class Product_Item_Fragment : Fragment() {
    private lateinit var viewModel: Kunstwerk_ItemViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
         val binding: FragmentProductItemBinding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_product__item_,
            container,
            false
        )
        // Get the viewmodel
        viewModel = ViewModelProvider(this).get(Kunstwerk_ItemViewModel::class.java)

        binding.kunstwerkViewModel = viewModel


        // Specify the current activity as the lifecycle owner of the binding. This is used so that
        // the binding can observe LiveData updates
        binding.setLifecycleOwner(this)
       return binding.root

    }
}