package com.example.authentication_app

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authentication_app.databinding.ActivityGetStartedBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.MainScope

class GetStarted_Activity : AppCompatActivity() {
    private var binding: ActivityGetStartedBinding?=null//binding var used to connect layout xml with code kotin,"?" mean it can be null
    override fun onCreate(savedInstanceState: Bundle?) { //run when open screen
        super.onCreate(savedInstanceState)
        binding= ActivityGetStartedBinding.inflate(layoutInflater)
        setContentView(binding?.root)///display UI

        binding?.cvGetStarted?.setOnClickListener {
            startActivity(Intent(this, SignIn_Activity::class.java))
            finish()
        }
        val auth= Firebase.auth
        if(auth.currentUser!=null){
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}