package com.jaiswal.jwtspringboot.MainActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.jaiswal.jwtspringboot.R;

import ApiResponses.ApiResponse;
import ModelClass.RegisterModel;
import ModelClass.LoginResponse;
import RetrofitClass.ApiServices;
import RetrofitClass.RetrofitClient;
import TokenClass.SharePreferenceTokenManager;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class MainActivity extends AppCompatActivity {

    Button btnSignUp;
    EditText edName,edEmail,edPassword,edPhone;
    String name,email,password,phone;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        edName = findViewById(R.id.edName);
        edEmail = findViewById(R.id.edEmail);
        edPassword = findViewById(R.id.edPassword);
        edPhone = findViewById(R.id.edPhone);
        btnSignUp = findViewById(R.id.btnSignUp);

        btnSignUp.setOnClickListener(v -> {
            register();
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    public void register(){

        name = edName.getText().toString();
        email = edEmail.getText().toString();
        password = edPassword.getText().toString();
        phone = edPhone.getText().toString();

        RegisterModel registerModel = new RegisterModel(name,email,password,phone,null,null,"LOCAL","user","active",System.currentTimeMillis());
        Retrofit retrofit = RetrofitClient.getAuthFreeRetrofit();
        ApiServices apiServices = retrofit.create(ApiServices.class);
        apiServices.postRegister(registerModel).enqueue(new Callback<ApiResponse<LoginResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<LoginResponse>> call, Response<ApiResponse<LoginResponse>> response) {

                if (response.isSuccessful()&&response.body()!=null&&response.body().getData()!=null){

                    SharePreferenceTokenManager sharePreferenceTokenManager = new SharePreferenceTokenManager(MainActivity.this);

                    LoginResponse loginResponse = response.body().getData();

                    sharePreferenceTokenManager.saveToke(loginResponse.getAccessToken(), loginResponse.getRefreshToken());

                    Toast.makeText(MainActivity.this, "Register Success", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this, SplashScreen.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();

                }
            }

            @Override
            public void onFailure(Call<ApiResponse<LoginResponse>> call, Throwable throwable) {
                Toast.makeText(MainActivity.this, "Message : "+throwable.getMessage(), Toast.LENGTH_SHORT).show();
                throwable.printStackTrace();
            }
        });
    }

}