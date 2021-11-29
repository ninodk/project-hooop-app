package com.example.devops_project_android_2122_h2_android.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.example.devops_project_android_2122_h2_android.R
import com.example.devops_project_android_2122_h2_android.ui.home.HomeFragment
import com.example.devops_project_android_2122_h2_android.ui.kunstwerkItem.Product_Item_Fragment
import com.example.devops_project_android_2122_h2_android.ui.overons.OverOns_Fragment

import com.example.devops_project_android_2122_h2_android.ui.fragments.KunstwerkFragment
import com.example.devops_project_android_2122_h2_android.ui.kunstwerkToevoegen.KunstwerkToevoegenFragment
import com.example.devops_project_android_2122_h2_android.ui.login.LoginFragment
//import com.example.devops_project_android_2122_h2_android.ui.fragments.schilderijen_toon
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {


    //Voor Nagivatie
    lateinit var toggle: ActionBarDrawerToggle

    //Voor Fragments toe te voegen aan Navigatie
    lateinit var drawerLayout: DrawerLayout

    //Navigation Docent
    private lateinit var appBarConfiguration: AppBarConfiguration


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        drawerLayout = findViewById(R.id.drawerLayout)


//        val navController = this.findNavController(R.id.navHostFragment)
//        NavigationUI.setupActionBarWithNavController(this, navController, drawerLayout)



        val navView : NavigationView = findViewById(R.id.navView)
        val navController = this.findNavController(R.id.navHostFragment)
        NavigationUI.setupActionBarWithNavController(this, navController, drawerLayout)

        appBarConfiguration = AppBarConfiguration(navController.graph, drawerLayout)
        NavigationUI.setupWithNavController(navView, navController)


        //Voor Nagivatie
        //open en close in values
        toggle = ActionBarDrawerToggle(this,drawerLayout,R.string.open,R.string.close)
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

//        navView.setNavigationItemSelectedListener {
//            it.isChecked = true
//            when(it.itemId){
//                R.id.nav_home-> replaceFragment(HomeFragment(),it.title.toString())
//                R.id.nav_schilderij-> replaceFragment(KunstwerkFragment(),it.title.toString())
//                R.id.nav_schilderij_item-> replaceFragment(Product_Item_Fragment(),it.title.toString())
////                R.id.nav_login-> replaceFragment(LoginFragment(),it.title.toString())
//                R.id.nav_kunstwerk_toevoegen-> replaceFragment(KunstwerkToevoegenFragment(),it.title.toString())
//                R.id.nav_Overons-> replaceFragment(OverOns_Fragment(),it.title.toString())
//                R.id.nav_share-> Toast.makeText(applicationContext,"Clicked Share",Toast.LENGTH_SHORT).show()
//            }
//            true
//        }

    }
    override fun onSupportNavigateUp(): Boolean {
        val navController = this.findNavController(R.id.navHostFragment)
        return NavigationUI.navigateUp(navController, drawerLayout)
    }

    //Een methode die de juiste fragmenten veranderen
//    private fun replaceFragment(fragment: Fragment, title: String){
//        val fragmentManager = supportFragmentManager
//        val fragmentTransaction = fragmentManager.beginTransaction()
//        fragmentTransaction.replace(R.id.frameLayout,fragment)
//        fragmentTransaction.commit()
//        drawerLayout.closeDrawers()
//        setTitle(title)
//    }


    //Om te kijken of de menu Item aangevinkt is of niet
//    override fun onOptionsItemSelected(item: MenuItem): Boolean {
//        if (toggle.onOptionsItemSelected(item)){
//            return true
//        }
//        return super.onOptionsItemSelected(item)
//    }

}