package simple;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FileUploadExample {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new FirefoxDriver();

	        driver.manage().window().maximize();

	        driver.get("https://the-internet.herokuapp.com/upload");
	        WebElement upload=driver.findElement(By.id("file-upload"));

	        upload.sendKeys("TestData.xlsx");

	        driver.findElement(By.id("file-submit")).click();

	        Thread.sleep(3000);

	        driver.quit();

	}

}
