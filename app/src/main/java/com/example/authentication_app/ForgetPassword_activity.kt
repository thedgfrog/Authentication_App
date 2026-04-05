package com.example.authentication_app

import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import android.view.View
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.authentication_app.databinding.ActivityForgetPasswordBinding
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class ForgetPassword_activity : Base_Activity() {
    private lateinit var auth: FirebaseAuth
    private var binding: ActivityForgetPasswordBinding?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityForgetPasswordBinding.inflate(layoutInflater)

        setContentView(binding?.root)

        auth= Firebase.auth

        binding?.btnForgotPasswordSubmit?.setOnClickListener {
            resetPassword()
        }

        // Thay thế cho onBackPressed()
        onBackPressedDispatcher.addCallback(this) {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }
    private fun resetPassword(){
        val email=binding?.etForgotPasswordEmail?.text.toString().trim()
        if(validateForm(email)){
            showProgressBar()
            auth.sendPasswordResetEmail(email).addOnCompleteListener { task ->
                hideProgressBar()
                if(task.isSuccessful){
                    binding?.tilEmailForgetPassword?.visibility= View.GONE
                    binding?.tvSubmitMsg?.visibility=View.VISIBLE
                    binding?.btnForgotPasswordSubmit?.visibility=View.GONE
                }else{
                    showToast(this, task.exception?.message ?: "Can not reset your password, try again sometimes")
                }
            }
        }

    }
    private fun validateForm(email: String): Boolean {
        binding?.tilEmailForgetPassword?.error = null
        return when {
            TextUtils.isEmpty(email) -> {
                binding?.tilEmailForgetPassword?.error = "Email cannot be empty"
                false
            }
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                binding?.tilEmailForgetPassword?.error = "Enter valid email address"
                false
            }
            else -> true
        }
    }
}