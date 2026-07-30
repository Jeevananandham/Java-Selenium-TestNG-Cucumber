package simple;

import org.testng.annotations.Test;



import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginDataProvider {

    @DataProvider(name = "users")
    public Object[][] loginData() {

        return new Object[][] {
            {"standard_user", "secret_sauce"},
            {"locked_user", "secret_sauce"},
            {"problem_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "users")
    public void login(String user, String pass) {

        System.out.println("Trying login with: " + user + " / " + pass);
    }
}