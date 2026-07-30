package simple;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FindElementsExample {

	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com");

       
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

      
        List<WebElement> products =
                driver.findElements(By.className("inventory_item_name"));

        System.out.println("Total products: " + products.size());

        for (WebElement product : products) {
            System.out.println(product.getText());
        }

        driver.quit();

	}

}
