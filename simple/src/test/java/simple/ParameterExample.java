package simple;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterExample {

    @Test
    @Parameters({"username", "password"})
    public void login(String user, String pass) {

        System.out.println("Username: " + user);
        System.out.println("Password: " + pass);
    }
}