package com.example.authentication_app


import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns

import com.example.authentication_app.databinding.ActivitySignUpBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class SignUp_activity : Base_Activity() {
    private var binding: ActivitySignUpBinding?=null
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivitySignUpBinding.inflate(layoutInflater)

        setContentView(binding?.root)

        auth= Firebase.auth

        binding?.tvLoginPage?.setOnClickListener {
            startActivity(Intent(this, SignIn_Activity::class.java))
            finish()
        }
        binding?.btnSignUp?.setOnClickListener {registerUser()}
    }
    private fun registerUser(){
        var name=binding?.etSinUpName?.text.toString()
        var email=binding?.etSinUpEmail?.text.toString()
        var pass=binding?.etSinUpPassword?.text.toString()
        if(validateForm(name,email,pass)){
            showProgressBar()
            auth.createUserWithEmailAndPassword(email,pass)
                .addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        showToast(this,"User id created successfully")
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    }else{
                    showToast(this,"User id not created. Try again later")
                    hideProgressBar()}
                }
        }
    }

    private fun validateForm(name: String, email: String, pass: String?): Boolean {
        return when {
            TextUtils.isEmpty(name)->{
                binding?.tilName?.error = "Enter name"
                false
            }
            TextUtils.isEmpty(email) && !Patterns.EMAIL_ADDRESS.matcher(email).matches()->{
                binding?.tilEmail?.error = "Enter valid email address"
                false
            }
            TextUtils.isEmpty(pass)->{
                binding?.tilPassword?.error = "Enter password"
                false
            }
            else -> { true }
        }
    }
}