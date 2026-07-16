package ModelClass;

public class GoogleTokenModel {
    public String googleId;

    public GoogleTokenModel(){

    }
    public GoogleTokenModel(String googleId) {
        this.googleId = googleId;
    }

    public String getGoogleId() {
        return googleId;
    }

    public void setGoogleId(String googleId) {
        this.googleId = googleId;
    }
}
