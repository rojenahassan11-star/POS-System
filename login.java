public class Login {

    public boolean authenticate(String username, String password) {
        if(username.equals("admin") && password.equals("1234")) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Login login = new Login();
        boolean result = login.authenticate("admin", "1234");

        if(result) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }
    }
}