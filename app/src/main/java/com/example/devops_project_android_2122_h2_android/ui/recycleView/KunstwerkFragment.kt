package com.example.devops_project_android_2122_h2_android.ui.recycleView

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.databinding.FragmentHomeBinding
import com.example.devops_project_android_2122_h2_android.databinding.FragmentRecycleviewBinding
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabase

class KunstwerkFragment : Fragment() {

    private lateinit var binding: FragmentRecycleviewBinding

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?,
                              savedInstanceState: Bundle?): View? {

         binding = DataBindingUtil.inflate(
            inflater, R.layout.fragment_recycleview, container, false)

        //Get an instance of the appContext to setup the database
        val application = requireNotNull(this.activity).application

        val dataSource = HoopDatabase.getInstance(application).hoopDatabaseDAO

        //use a factory to pass the database reference to the viewModel
        val viewModelFactory = KunstwerkRecycleviewViewModelFactory(dataSource, application)

        val viewModel =
            ViewModelProvider(
                this, viewModelFactory).get(KunstwerkToonViewModel::class.java)

        //databinding
        binding.kunstwerkRecycleViewViewModel = viewModel
        binding.lifecycleOwner = this

        setOnClickListeners()

        //filling the list: Kunstwerk adapter
        val adapter = KunstwerkenRecycleViewAdapter(KunstwerkRecycleviewListener {
            kunstwerkId ->  viewModel.onKunstwerkClicked(kunstwerkId)
        })
        binding.schilderijenRecyclerView.adapter = adapter

        viewModel.navigateToKunstwerk.observe(this, Observer { kunstwerk -> kunstwerk?.let {
            this.findNavController().navigate(
                KunstwerkFragmentDirections.actionKunstwerkFragment2ToProductItemFragment())
            viewModel.onKunstwerkNavigated()
        } })

        //watch the data:
        viewModel.kunstwerken.observe(viewLifecycleOwner, Observer{
            it?.let {
                adapter.submitList(it)
            }
            //don't change the adapters data, use the ListAdapter feature:
            // adapter.submitList(it)
        })
        return binding.root
    }

    private fun setOnClickListeners() {

        binding.menuNav5.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_kunstwerkFragment2_to_LoginFragment)
        )
        binding.menuNav1.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_kunstwerkFragment2_to_homeFragment)
        )
        binding.menuNav4.setOnClickListener(
            Navigation.createNavigateOnClickListener(R.id.action_kunstwerkFragment2_to_kunstwerkToevoegenFragment)
        )

    }
}