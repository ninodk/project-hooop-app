package com.example.devops_project_android_2122_h2_android.ui.kunstwerkToevoegen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.databinding.FragmentKunstwerkToevoegenBinding
import com.example.devops_project_android_2122_h2_android.ui.database.HoopDatabase

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [KunstwerkToevoegenFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class KunstwerkToevoegenFragment : Fragment() {
    lateinit var binding : FragmentKunstwerkToevoegenBinding
    lateinit var viewModel : KunstwerkToevoegenViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_kunstwerk_toevoegen, container, false)

        //Get an instance of the appContext to setup the database
        val appContext = requireNotNull(this.activity).application
        val dataSource = HoopDatabase.getInstance(appContext).hoopDatabaseDAO

        //use a factory to pass the database reference to the viewModel
        val viewModelFactory = KunstwerkViewModelFactory(dataSource, appContext)
        viewModel = ViewModelProvider(this, viewModelFactory).get(KunstwerkToevoegenViewModel::class.java)

        binding.viewModel = viewModel

        //this call allows to automatically update the livedata
        //Meaning: no more resets or whatsoever
        binding.setLifecycleOwner (this)

        setOnClickListeners()
        viewModel.saveEvent.observe(viewLifecycleOwner, Observer {
                saveEvent -> if(saveEvent){
            viewModel.saveJoke(binding.editTextTextPersonName.text.toString())
            //navigate back to the joke screen
            //view?.findNavController()?.navigate(AddJokeFragmentDirections.actionAddJokeFragmentToJokeFragment())
            viewModel.saveEventDone()
        }
        })


        return binding.root

    }

    private fun setOnClickListeners() {

        binding.menuNav5.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_kunstwerkToevoegenFragment_to_LoginFragment)
        )
        binding.menuNav1.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_kunstwerkToevoegenFragment_to_homeFragment)
        )
        binding.menuNavMidden.setOnClickListener(
                Navigation.createNavigateOnClickListener(R.id.action_kunstwerkToevoegenFragment_to_kunstwerkFragment2)
        )

    }
}