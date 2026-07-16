package TokenClass;

import java.io.IOException;

import ApiResponses.ApiResponse;
import ModelClass.RefreshTokenModel;
import ModelClass.LoginResponse;
import RetrofitClass.ApiServices;
import RetrofitClass.RetrofitClient;
import okhttp3.Authenticator;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

public class TokenAuthenticator implements Authenticator {
    private SharePreferenceTokenManager sharePreferenceTokenManager;

    public TokenAuthenticator(SharePreferenceTokenManager sharePreferenceTokenManager){
        this.sharePreferenceTokenManager=sharePreferenceTokenManager;
    }

    @Override
    public Request authenticate(Route route, Response response) throws IOException {

        if (responseCount(response)>=2){
            return null;
        }

        String refreshToken = sharePreferenceTokenManager.refreshToken();

        if (refreshToken==null||refreshToken.isEmpty()){
            sharePreferenceTokenManager.clearToken();
            return null;
        }

        try {
            ApiServices apiServices = RetrofitClient.getAuthFreeRetrofit().create(ApiServices.class);

            retrofit2.Response<ApiResponse<LoginResponse>> refreshResponse = apiServices.postRefreshToken(new RefreshTokenModel(refreshToken)).execute();

            if (refreshResponse.isSuccessful()&&refreshResponse.body()!=null&&refreshResponse.body().getData()!=null){

                 LoginResponse loginResponse = refreshResponse.body().getData();

                 sharePreferenceTokenManager.saveToke(loginResponse.getAccessToken(), loginResponse.getRefreshToken());

                 return response.request().newBuilder().header("Authorization","Bearer "+ loginResponse.getAccessToken()).build();
             }
        } catch (Exception e) {
            e.printStackTrace();
        }
        sharePreferenceTokenManager.clearToken();
        return null;
    }

    private int responseCount(Response response){
        int count=1;
        while ((response=response.priorResponse())!=null) {
            count++;
        }
        return count;
    }
}
