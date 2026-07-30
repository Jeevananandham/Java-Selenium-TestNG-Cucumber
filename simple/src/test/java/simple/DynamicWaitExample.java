package simple;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicWaitExample {

	public static void main(String[] args) {
		 WebDriver driver = new FirefoxDriver();

	        driver.manage().window().maximize();

	        driver.get("https://qaplayground.vercel.app/");

	       
	        driver.findElement(By.xpath("//button[contains(text(),'Trigger 3s Wait')]"))
	                .click();
	        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(100));
	        WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//*[contains(text(),'Element visible after wait')]")));

	        System.out.println(element.getText());

	        driver.quit();

	}

}
