package simple;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CheckBoxExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		 WebDriver driver = new FirefoxDriver();

	        driver.manage().window().maximize();

	        driver.get("https://dotesthere.com/");
	        WebElement checkbox =driver.findElement(By.id("checkbox1"));
	        if(!checkbox.isSelected()) {

	            checkbox.click();

	            System.out.println("Checkbox Selected");
	        }

	        Thread.sleep(3000);

	        driver.quit();

	}

}
