package TokenClass;

import android.util.Log;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {

    private SharePreferenceTokenManager sharePreferenceTokenManager;

    public AuthInterceptor(SharePreferenceTokenManager sharePreferenceTokenManager){
        this.sharePreferenceTokenManager=sharePreferenceTokenManager;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {

        Request originalRequest = chain.request();
        String token = sharePreferenceTokenManager.accessToken();

        if (token==null){
            return chain.proceed(originalRequest);
        }
        Request newRequest = originalRequest.newBuilder()
                .addHeader("Authorization","Bearer "+token)
                .build();

        return chain.proceed(newRequest);
    }
}
