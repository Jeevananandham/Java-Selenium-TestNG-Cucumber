package simple;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class UploadWithAutoIT {

	public static void main(String[] args) throws IOException, InterruptedException {
		
	     WebDriver driver = new FirefoxDriver();

	        driver.manage().window().maximize();

	        driver.get("https://the-internet.herokuapp.com/upload");

	        // Locate upload element
	        var upload =driver.findElement(By.id("file-upload"));

	        
	        JavascriptExecutor js=(JavascriptExecutor) driver;

	        js.executeScript("arguments[0].click();", upload);

	        Runtime.getRuntime().exec("C:\\Users\\jeeva\\OneDrive\\Documents\\upload.exe");
	     

	        Thread.sleep(5000);
	        driver.findElement(By.id("file-submit")).click();

	        driver.quit();
	
     

       
		
		

	}

}
