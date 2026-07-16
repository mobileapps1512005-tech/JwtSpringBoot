package Login;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.material.card.MaterialCardView;
import com.jaiswal.jwtspringboot.MainActivity.MainActivity;
import com.jaiswal.jwtspringboot.MainActivity.SplashScreen;
import com.jaiswal.jwtspringboot.R;
import ApiResponses.ApiResponse;
import ModelClass.GoogleLoginModel;
import ModelClass.GoogleTokenModel;
import ModelClass.LoginModel;
import ModelClass.LoginResponse;
import RetrofitClass.ApiServices;
import RetrofitClass.RetrofitClient;
import TokenClass.SharePreferenceTokenManager;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class LoginActivity extends AppCompatActivity {
EditText edEmail,edPassword;
Button btnSignIn,btnSignUp;
MaterialCardView google;
String email,password;
GoogleSignInClient googleSignInClient;
ActivityResultLauncher<Intent> googleLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        edEmail = findViewById(R.id.edEmail);
        edPassword = findViewById(R.id.edPassword);
        google = findViewById(R.id.google);
        btnSignIn = findViewById(R.id.btnSignIn);
        btnSignUp = findViewById(R.id.btnSignUp);

        btnSignIn.setOnClickListener(v -> {
            login();
        });

        btnSignUp.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
        });

        google.setOnClickListener(v -> {
            loginWithGoogle();
        });


        GoogleSignInOptions signInOptions = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .requestIdToken(getString(R.string.default_web_client_id))
                .build();

        googleSignInClient = GoogleSignIn.getClient(LoginActivity.this, signInOptions);

        googleLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),rest->{
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(rest.getData());
            try {
                GoogleSignInAccount account = task.getResult(ApiException.class);

                String tokenId = account.getIdToken();

                googleApiCall(tokenId);

            } catch (ApiException e) {
                e.printStackTrace();
                Toast.makeText(this, "Message : "+e, Toast.LENGTH_SHORT).show();
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void login(){

        email = edEmail.getText().toString();
        password = edPassword.getText().toString();

       if (email.isEmpty()){
           edEmail.requestFocus();
           edEmail.setError("Email can't empty...");
           return;
       } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
           edEmail.requestFocus();
           edEmail.setError("Invalid email try again...");
           return;
       } else if (password.isEmpty()) {
           edPassword.requestFocus();
           edPassword.setError("Password can't empty...");
           return;
       } else if (!password.matches("[a-zA-Z0-9]+")) {
           edPassword.requestFocus();
           edPassword.setError("Invalid password try again...");
           return;
       }
       SharePreferenceTokenManager sharePreferenceTokenManager = new SharePreferenceTokenManager(LoginActivity.this);
        LoginModel loginModel = new LoginModel(email,password);
        Retrofit retrofit = RetrofitClient.getAuthFreeRetrofit();
        ApiServices apiServices = retrofit.create(ApiServices.class);

        apiServices.postLogin(loginModel).enqueue(new Callback<ApiResponse<LoginResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<LoginResponse>> call, Response<ApiResponse<LoginResponse>> response) {
                  if (response.isSuccessful()&&response.body()!=null&&response.body().getData()!=null){
                    LoginResponse loginResponse = response.body().getData();
                    sharePreferenceTokenManager.saveToke(loginResponse.getAccessToken(), loginResponse.getRefreshToken());
                      Toast.makeText(LoginActivity.this, "Login SuccessFully....", Toast.LENGTH_SHORT).show();
                      startActivity(new Intent(LoginActivity.this, SplashScreen.class));
                      finish();
                  }else {
                      Toast.makeText(LoginActivity.this, "Email and Password InValid", Toast.LENGTH_SHORT).show();
                  }
            }

            @Override
            public void onFailure(Call<ApiResponse<LoginResponse>> call, Throwable throwable) {
                Toast.makeText(LoginActivity.this, throwable.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });


    }

    public void loginWithGoogle(){
        Intent intent = googleSignInClient.getSignInIntent();
        googleLauncher.launch(intent);

    }

    private void googleApiCall(String idToken){

        GoogleTokenModel googleTokenModel = new GoogleTokenModel(idToken);

        Retrofit retrofit = RetrofitClient.getAuthFreeRetrofit();
        ApiServices apiServices = retrofit.create(ApiServices.class);

        apiServices.postGoogle(googleTokenModel).enqueue(new Callback<ApiResponse<GoogleLoginModel>>() {
            @Override
            public void onResponse(Call<ApiResponse<GoogleLoginModel>> call, Response<ApiResponse<GoogleLoginModel>> response) {

                if (response.isSuccessful()&&response.body()!=null&&response.body().getData()!=null){

                    GoogleLoginModel googleLoginModel = response.body().getData();


                    SharePreferenceTokenManager sharePreferenceTokenManager = new SharePreferenceTokenManager(LoginActivity.this);

                    sharePreferenceTokenManager.saveToke(googleLoginModel.getAccessToken(),googleLoginModel.getRefreshToken());

                    Toast.makeText(LoginActivity.this, "Google Login Success", Toast.LENGTH_SHORT).show();


                    startActivity(new Intent(LoginActivity.this, SplashScreen.class));

                    finish();
                }else {
                    Toast.makeText(LoginActivity.this, "Google Login Failed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<GoogleLoginModel>> call, Throwable throwable) {
                Toast.makeText(LoginActivity.this, throwable.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });
    }

}