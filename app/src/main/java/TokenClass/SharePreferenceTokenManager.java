package TokenClass;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;

public class SharePreferenceTokenManager {
   private SharedPreferences sharedPreferences;

    public SharePreferenceTokenManager(Context context){
       sharedPreferences = context.getSharedPreferences("AUTH",MODE_PRIVATE);
    }

    public void saveToke(String accessToken,String refreshToken){
        sharedPreferences.edit().putString("accessToken",accessToken).putString("refreshToken",refreshToken).apply();
    }

    public String accessToken(){
        return sharedPreferences.getString("accessToken",null);
    }

    public String refreshToken(){
        return sharedPreferences.getString("refreshToken",null);
    }

    public void clearToken(){
        sharedPreferences.edit().clear().apply();
    }

}
