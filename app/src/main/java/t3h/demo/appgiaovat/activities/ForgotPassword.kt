package t3h.demo.appgiaovat.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import t3h.demo.appgiaovat.R

class ForgotPassword : AppCompatActivity(), View.OnClickListener {
    private lateinit var editTextEmail : EditText
    private lateinit var editTextPassword : EditText
    private lateinit var editTextUsername : EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        editTextUsername = findViewById(R.id.rp_email)
        editTextEmail = findViewById(R.id.rp_email)
        editTextPassword = findViewById(R.id.rp_password)

        findViewById<Button>(R.id.rp_button).setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        if (v != null) {
            when(v.id) {
                R.id.rp_button -> ResetPassword()
            }
        }
    }

    private fun ResetPassword() {
        val email: String = editTextEmail.text.toString().trim()
        val username: String = editTextUsername.text.toString().trim()
        val password: String = editTextPassword.text.toString().trim()

        if(email.isEmpty()) {
            editTextEmail.error = "Email is required!"
            editTextEmail.requestFocus()
            return
        }

        if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.error = "Enter a valid email"
            editTextEmail.requestFocus()
            return
        }

        if(password.isEmpty()) {
            editTextPassword.error = "Password is required!"
            editTextPassword.requestFocus()
            return
        }

        if(password.length < 6) {
            editTextPassword.error = "Password should be at least 6-character long"
            editTextPassword.requestFocus()
            return
        }

        if(username.isEmpty()) {
            editTextUsername.error = "Name is required"
            editTextUsername.requestFocus()
            return
        }

        //do user registration using API call
    }
}