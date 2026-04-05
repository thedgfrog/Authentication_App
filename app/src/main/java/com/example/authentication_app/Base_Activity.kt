package com.example.authentication_app

import android.app.Dialog
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.example.authentication_app.databinding.ActivityBaseBinding

open class Base_Activity : AppCompatActivity() {
    private lateinit var  pb: Dialog
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_base)

    }
    fun showProgressBar(){
        pb=Dialog(this)
        pb.setContentView(R.layout.progress_bar)
        pb.setCancelable(false)
        pb.show()
    }
    fun hideProgressBar(){
        pb.hide()
    }
    fun showToast(activity: Base_Activity,msg:String){
        Toast.makeText(activity,msg,Toast.LENGTH_SHORT).show()

    }

}