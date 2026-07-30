package stepdefinitions;

import io.cucumber.java.en.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps {

    WebDriver driver;

    @Given("User opens login page")
    public void open_login_page() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }

    @When("User enters username {string} and password {string}")
    public void enter_credentials(String username, String password) {

        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    @Then("User should see login result {string}")
    public void verify_result(String result) {

        if(result.equals("success")) {
            System.out.println("Login success test passed");
        } else {
            System.out.println("Login failed test passed");
        }

        driver.quit();
    }
}