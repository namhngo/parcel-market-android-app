package t3h.demo.appgiaovat.activities

import android.os.Parcelable

data class ApiResponse(
    val StatusCode: Int,
    val Message: String,
    val Success: String,
    val data: Data?
)
data class Data(
    val UserId: Int,
    val Roles: String,
    val UserName: String,
    val RoleName: String,
    val AccessToken: String,
)
data class LoginRequest(
    val userName: String,
    val password: String
)
