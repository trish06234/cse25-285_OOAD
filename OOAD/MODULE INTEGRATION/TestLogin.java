public class TestLogin {

    public static void main(String[] args) {

        LoginController loginController = new LoginController();

        boolean loggedIn =loginController.login( "179007723", "59592"
                );

        if(loggedIn) {
            System.out.println("Login Successful");
        }
        else {
            System.out.println("Login Failed");
        }
    }
}
