package t3h.demo.appgiaovat.activities

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface ApiService {
    @Headers("Content-Type: application/json")
    @POST("api/Sys_Account/Login")
    fun login(@Body request: LoginRequest): Call<ApiResponse>
}
