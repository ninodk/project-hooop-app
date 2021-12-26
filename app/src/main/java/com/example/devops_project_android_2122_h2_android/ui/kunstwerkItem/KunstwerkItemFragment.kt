package com.example.devops_project_android_2122_h2_android.ui.kunstwerkItem

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.databinding.FragmentProductItemBinding



class Product_Item_Fragment : Fragment() {
    private lateinit var viewModel: Kunstwerk_ItemViewModel
    private lateinit var binding: FragmentProductItemBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        @Suppress("UNUSED_VARIABLE")
        val application = requireNotNull(activity).application
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_product__item_,
            container,
            false
        )
        setOnClickListeners()

        // Specify the current activity as the lifecycle owner of the binding. This is used so that
        // the binding can observe LiveData updates
        val artworkProperty = Product_Item_FragmentArgs.fromBundle(requireArguments()).selectedArtwork
        val viewModelFactory = KunstwerkItemViewModelFactory(artworkProperty, application)


        binding.viewModel = ViewModelProvider(
            this, viewModelFactory).get(Kunstwerk_ItemViewModel::class.java)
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