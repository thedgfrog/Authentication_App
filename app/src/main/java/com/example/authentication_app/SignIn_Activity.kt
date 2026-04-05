package com.example.authentication_app

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authentication_app.databinding.ActivitySignInBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class SignIn_Activity : Base_Activity() {
    private var binding: ActivitySignInBinding?=null
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivitySignInBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        //INI firebase
        auth= Firebase.auth

        binding?.tvRegister?.setOnClickListener {
            startActivity(Intent(this, SignUp_activity::class.java))
            // Thường không cần finish() ở đây để người dùng có thể quay lại màn hình đăng nhập
        }

        binding?.tvForgotPassword?.setOnClickListener {
            startActivity(Intent(this, ForgetPassword_activity::class.java))
        }

        binding?.btnSignIn?.setOnClickListener {
             signInUser()
        }
    }

    private fun signInUser(){
        val email = binding?.etSinInEmail?.text.toString().trim()
        val pass = binding?.etSinInPassword?.text.toString().trim()

        if(validateForm(email, pass)){
            showProgressBar()
            // SỬA LỖI: Đổi createUser thành signInWithEmailAndPassword
            auth.signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener { task ->
                    hideProgressBar()
                    if(task.isSuccessful){
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    } else {
                        showToast(this, "Login failed: ${task.exception?.message}")
                    }
                }
        }
    }

    private fun validateForm(email: String, pass: String): Boolean {
        // Reset errors
        binding?.tilEmail?.error = null
        binding?.tilPassword?.error = null

        return when {
            TextUtils.isEmpty(email) -> {
                binding?.tilEmail?.error = "Email cannot be empty"
                false
            }
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                binding?.tilEmail?.error = "Enter a valid email address"
                false
            }
            TextUtils.isEmpty(pass) -> {
                binding?.tilPassword?.error = "Enter password"
                false
            }
            pass.length < 6 -> {
                binding?.tilPassword?.error = "Password must be at least 6 characters"
                false
            }
            else -> true
        }
    }
}