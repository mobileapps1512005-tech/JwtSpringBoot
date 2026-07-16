package ModelClass;

public class RefreshTokenModel {
    String refreshToken;

    public RefreshTokenModel(){

    }

    public RefreshTokenModel(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }


}
