package com.jaiswal.jwtspringboot.MainActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.jaiswal.jwtspringboot.R;

import ApiResponses.ApiResponse;
import Login.LoginActivity;
import ModelClass.Rbac;
import ModelClass.RegisterModel;
import RetrofitClass.ApiServices;
import RetrofitClass.RetrofitServices;
import TokenClass.SharePreferenceTokenManager;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SplashScreen extends AppCompatActivity {

    LottieAnimationView lottieButter;
    SharePreferenceTokenManager sharePreferenceTokenManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);

        lottieButter = findViewById(R.id.lottieButter);
        lottieButter.playAnimation();

        sharePreferenceTokenManager = new SharePreferenceTokenManager(SplashScreen.this);

        Handler handler = new Handler(Looper.getMainLooper());

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
            checkLogin();
            }
        },3000);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void checkLogin() {

        String token = sharePreferenceTokenManager.accessToken();

        if (token == null || token.isEmpty()) {
            openLogin();
            return;
        }

        ApiServices apiServices = RetrofitServices.getRetrofit(SplashScreen.this, sharePreferenceTokenManager).create(ApiServices.class);

        apiServices.getRbac().enqueue(new Callback<ApiResponse<Rbac>>() {

            @Override
            public void onResponse(Call<ApiResponse<Rbac>> call, Response<ApiResponse<Rbac>> response) {

                if (response.isSuccessful() && response.body() != null && response.body().getData() != null) {

                    Rbac rbac = response.body().getData();
                    String role = rbac.getRole();

                    if ("admin".equals(role)) {
                        startActivity(new Intent(SplashScreen.this, Admin.class));
                    } else if ("owner".equals(role)) {
                        startActivity(new Intent(SplashScreen.this, Owner.class));
                    } else {
                        startActivity(new Intent(SplashScreen.this, User.class));
                    }
                    finish();
                } else {
                    sharePreferenceTokenManager.clearToken();
                    openLogin();
                }
            }
            @Override
            public void onFailure(Call<ApiResponse<Rbac>> call, Throwable throwable) {
                sharePreferenceTokenManager.clearToken();
                openLogin();
            }
        });
    }

    private void openLogin() {
        Intent intent = new Intent(SplashScreen.this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

}