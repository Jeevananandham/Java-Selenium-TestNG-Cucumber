package simple;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SimpleTestCases {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		 WebDriver driver = new FirefoxDriver();
	        driver.manage().window().maximize();

	        Thread.sleep(1000);
	        driver.get("https://www.saucedemo.com");

	        System.out.println("Title: " + driver.getTitle());

	        driver.quit();

	}

}
