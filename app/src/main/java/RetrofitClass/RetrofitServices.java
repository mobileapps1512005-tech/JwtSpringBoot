package RetrofitClass;

import android.content.Context;

import TokenClass.AuthInterceptor;
import TokenClass.SharePreferenceTokenManager;
import TokenClass.TokenAuthenticator;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitServices {

    public static Retrofit retrofit;

    public static Retrofit getRetrofit(Context context, SharePreferenceTokenManager sharePreferenceTokenManager){

        if (retrofit==null){
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .addInterceptor(new AuthInterceptor(sharePreferenceTokenManager))
                    .authenticator(new TokenAuthenticator(sharePreferenceTokenManager))
                    .build();
            retrofit = new Retrofit.Builder()
                    .baseUrl(RetrofitUrl.baseUrl)
                    .client(okHttpClient)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
}
