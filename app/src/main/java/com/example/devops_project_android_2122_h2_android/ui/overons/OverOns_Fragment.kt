package com.example.devops_project_android_2122_h2_android.ui.overons

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.navigation.Navigation
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.databinding.FragmentOverOnsBinding

class OverOns_Fragment : Fragment() {
    private lateinit var binding: FragmentOverOnsBinding

    @SuppressLint("UseRequireInsteadOfGet")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_over_ons_,
            container,
            false
        )

        val fm = getActivity()!!.getSupportFragmentManager()
        binding.telefoonIcon.setOnClickListener{
            var dialog = DialoogVensterFragment()
            dialog.show(fm,"custom Dialog")
        }

        setOnClickListeners()
        // Specify the current activity as the lifecycle owner of the binding. This is used so that
        // the binding can observe LiveData updates
        binding.setLifecycleOwner(this)
        return binding.root



    }

    private fun setOnClickListeners() {

        binding.menuNav5.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_overOns_Fragment_to_LoginFragment)
        )
        binding.menuNav1.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_overOns_Fragment_to_homeFragment)
        )
        binding.menuNav4.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_overOns_Fragment_to_kunstwerkToevoegenFragment)
        )
        binding.menuNavMidden.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_overOns_Fragment_to_kunstwerkFragment2)
        )
    }


}