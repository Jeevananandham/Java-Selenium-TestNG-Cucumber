package simple;

import org.testng.annotations.Test;

public class GroupingEx {
  
	@Test(groups = {"smoke"})
    public void loginTest() {
        System.out.println("Login Test");
    }

    @Test(groups = {"smoke"})
    public void homePageTest() {
        System.out.println("Home Page Test");
    }

    @Test(groups = {"regression"})
    public void paymentTest() {
        System.out.println("Payment Test");
    }

    @Test(groups = {"regression"})
    public void logoutTest() {
        System.out.println("Logout Test");
    }
}
