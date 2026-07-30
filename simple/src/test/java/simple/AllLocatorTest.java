package simple;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
public class AllLocatorTest {

	public static void main(String[] args) throws InterruptedException {
		//WebDriverManager.chromedriver().setup();
        //WebDriver driver = new ChromeDriver();
		WebDriverManager.firefoxdriver().setup();
        WebDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        // 🔹 1. ID Locator
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        // 🔹 2. NAME Locator
        driver.findElement(By.name("password"))
              .sendKeys("secret_sauce");

        // 🔹 3. CSS Selector
        driver.findElement(By.cssSelector("#login-button")).click();

        Thread.sleep(2000);

        // 🔹 4. CLASS NAME
        driver.findElement(By.className("shopping_cart_link")).click();

        Thread.sleep(2000);

        driver.navigate().back();

        // 🔹 5. XPATH
        driver.findElement(By.xpath("//*[@id=\"add-to-cart-sauce-labs-backpack\"]"))
              .click();

        // 🔹 6. CSS Selector (attribute)
        driver.findElement(By.cssSelector("a.shopping_cart_link")).click();

        Thread.sleep(2000);

        // 🔹 7. LINK TEXT (menu open first)
        driver.navigate().back();
        driver.findElement(By.id("react-burger-menu-btn")).click();

        Thread.sleep(2000);

        driver.findElement(By.linkText("Logout")).click();

        Thread.sleep(2000);

        // 🔹 8. PARTIAL LINK TEXT
        driver.findElement(By.partialLinkText("Swag")).click(); // Example

        Thread.sleep(15000);
        // 🔹 9. TAG NAME (count elements)
        int inputs = driver.findElements(By.tagName("input")).size();
        System.out.println("Total input fields: " + inputs);

        driver.quit();

	}

}
/*
Locator				Example Used
ID					username field
Name				password field
CSS					login button
ClassName			cart icon
XPath				add to cart
LinkText			Logout
PartialLinkText		Swag
TagName				count input fields */