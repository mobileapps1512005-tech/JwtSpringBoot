package ModelClass;

public class RegisterModel {

    private String name;
    private String email;
    private String password;
    private String phone;
    private String providerId;
    private String picture;
    private String authProvider;
    private String role;
    private String status;
    private Long createAt;

    private RegisterModel(){

    }

    public RegisterModel(String name, String email, String password, String phone, String providerId, String picture, String authProvider, String role, String status, Long createAt) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.providerId = providerId;
        this.picture = picture;
        this.authProvider = authProvider;
        this.role = role;
        this.status = status;
        this.createAt = createAt;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getProviderId() {
        return providerId;
    }

    public void setProviderId(String providerId) {
        this.providerId = providerId;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getAuthProvider() {
        return authProvider;
    }

    public void setAuthProvider(String authProvider) {
        this.authProvider = authProvider;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getCreatAt() {
        return createAt;
    }

    public void setCreatAt(Long creatAt) {
        this.createAt = creatAt;
    }
}
