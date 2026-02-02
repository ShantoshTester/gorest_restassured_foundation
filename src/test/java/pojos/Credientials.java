package pojos;

public class Credientials {

    String username;
    String password;

    public Credientials(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // generate getters and setters for the above fields

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
