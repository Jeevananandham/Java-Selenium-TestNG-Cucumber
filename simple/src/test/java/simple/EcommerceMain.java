package simple;
import simple.LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import simple.CheckoutPage;
import simple.ProductPage;
public class EcommerceMain {

    public static void main(String[] args) throws InterruptedException {

        //WebDriverManager.chromedriver().setup();
    	WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        // Login
        LoginPage login = new LoginPage(driver);
        login.login("standard_user", "secret_sauce");

        Thread.sleep(2000);

        // Product
        ProductPage product = new ProductPage(driver);
        product.addProduct();
        product.openCart();

        Thread.sleep(2000);

        // Checkout
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.completeCheckout("Jeeva", "Test", "600001");

        System.out.println("✅ Order placed successfully!");

        Thread.sleep(3000);
        driver.quit();
    }
}
