package t3h.demo.appgiaovat.activities

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import okhttp3.FormBody
import okhttp3.MediaType.Companion.toMediaType
import t3h.demo.appgiaovat.R

import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class LogIn : AppCompatActivity(), View.OnClickListener {
    private lateinit var editTextEmail_Name : EditText
    private lateinit var editTextPassword : EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_log_in)

        editTextEmail_Name = findViewById(R.id.login_email)
        editTextPassword = findViewById(R.id.login_password)

        findViewById<TextView>(R.id.forgot_pass).setOnClickListener(this)
        findViewById<Button>(R.id.login_button).setOnClickListener(this)
        findViewById<TextView>(R.id.signup_navigate).setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        if (v != null) {
            when(v.id) {
                R.id.forgot_pass -> navigateToResetPassActivity()
                R.id.login_button -> userLogin()

                //Navigate to sign up screen
                R.id.signup_navigate -> navigateToSignUpActivity()
            }
        }
    }

    private fun userLogin() {
        val email: String = editTextEmail_Name.text.toString().trim()
        val password: String = editTextPassword.text.toString().trim()

        if(email.isEmpty()) {
            editTextEmail_Name.error = "Username is required!"
            editTextEmail_Name.requestFocus()
            return
        }

//        if(!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
//            editTextEmail_Name.error = "Enter a valid email"
//            editTextEmail_Name.requestFocus()
//            return
//        }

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

        //Login using API call
        runOnUiThread {
            // Call the login function from a coroutine using runBlocking
            runBlocking {
                val result = login(email, password)
            }
        }

    }
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun navigateToSuccessActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToSignUpActivity() {
        val intent = Intent(this, SignUp::class.java)
        startActivity(intent)
    }

    private fun navigateToResetPassActivity() {
        val intent = Intent(this, ForgotPassword::class.java)
        startActivity(intent)
    }

    // Hàm gọi API login
    private fun login(username: String, password: String) {

        val apiService = ApiClient.apiService
        val request = LoginRequest(username, password)

        val call = apiService.login(request)

        call.enqueue(object : Callback<ApiResponse> {
            override fun onResponse(call: Call<ApiResponse>, response: Response<ApiResponse>) {
                if (response.isSuccessful) {
                    val apiResponse = response.body()
                    if (apiResponse != null) {
                        // Xử lý đăng nhập thành công
                        val message = apiResponse.StatusCode
                        // Thực hiện các hành động sau khi đăng nhập thành công
                        if(message == 200){
                            navigateToSuccessActivity()
                        }
                        else{
                            showToast("Login failed.")
                        }
                    } else {
                        // Xử lý đăng nhập không thành công
                        val message = apiResponse?.StatusCode ?: "Login failed."
                        // Hiển thị thông báo lỗi đăng nhập
                        showToast("Unexpected response from the server. Please try again.")
                    }
                } else {
                    // Xử lý lỗi trong phản hồi từ API
                    // Hiển thị thông báo lỗi đăng nhập
                    showToast("Failed to connect to the server. Please try again later.")
                }
            }

            override fun onFailure(call: Call<ApiResponse>, t: Throwable) {
                // Xử lý lỗi khi gọi API
                // Hiển thị thông báo lỗi đăng nhập
                showToast("Failed to connect to the server. Please check your internet connection.")
            }
        })
    }

}





