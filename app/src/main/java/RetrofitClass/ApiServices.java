package RetrofitClass;

import ApiResponses.ApiResponse;
import ModelClass.GoogleLoginModel;
import ModelClass.GoogleTokenModel;
import ModelClass.LoginModel;
import ModelClass.LogoutToken;
import ModelClass.Rbac;
import ModelClass.RefreshTokenModel;
import ModelClass.RegisterModel;
import ModelClass.LoginResponse;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiServices {

    @POST("/register")
    Call<ApiResponse<LoginResponse>> postRegister(@Body RegisterModel registerModel);

    @POST("/login")
    Call<ApiResponse<LoginResponse>> postLogin(@Body LoginModel loginModel);

    @GET("/rbac")
    Call<ApiResponse<Rbac>> getRbac();

    @POST("/refreshToken")
    Call<ApiResponse<LoginResponse>> postRefreshToken(@Body RefreshTokenModel refreshTokenModel);

    @POST("/logout")
    Call<ApiResponse<LoginResponse>> postLogout(@Body LogoutToken logoutToken);

    @POST("/google")
    Call<ApiResponse<GoogleLoginModel>> postGoogle(@Body GoogleTokenModel googleTokenModel);


}
