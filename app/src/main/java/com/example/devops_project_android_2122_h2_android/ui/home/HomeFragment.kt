package com.example.devops_project_android_2122_h2_android.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import androidx.navigation.ui.NavigationUI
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


        // Specify the current activity as the lifecycle owner of the binding. This is used so that
        // the binding can observe LiveData updates
        binding.setLifecycleOwner(this)
        return binding.root

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return NavigationUI.onNavDestinationSelected(item!!,
                requireView().findNavController())
                || super.onOptionsItemSelected(item)
    }

    private fun setOnClickListeners() {
        binding.Categorie1.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_kunstwerkFragment2)
        )
        binding.menuNav5.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_LoginFragment)
        )
        binding.menuNavMidden.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_kunstwerkFragment2)
        )
        binding.menuNav4.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_kunstwerkToevoegenFragment)
        )
        binding.UitgelichtProduct1.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_product_Item_Fragment)
        )
        binding.menuNav2.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_homeFragment_to_kunstwerkOverviewFromAPIFragment)
        )
    }

}