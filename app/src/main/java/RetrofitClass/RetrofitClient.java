package RetrofitClass;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    public static Retrofit authFreeRetrofit;
    public static Retrofit getAuthFreeRetrofit(){
        if (authFreeRetrofit==null){
           authFreeRetrofit =  new Retrofit.Builder()
                     .baseUrl(RetrofitUrl.baseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return authFreeRetrofit;
    }
}
