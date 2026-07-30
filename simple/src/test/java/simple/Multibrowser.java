package simple;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Multibrowser {
	
	public WebDriver driver;

	  @Parameters("browser")

	  @BeforeClass

	  

	  public void beforeTest(String browser) {

	  

	  if(browser.equalsIgnoreCase("firefox")) {
		 
	
		  driver = new FirefoxDriver();	  

	  }else if (browser.equalsIgnoreCase("chrome")) { 

		  

		  driver = new ChromeDriver();

	  } 

	  

	  driver.get("https://www.google.com/"); 

	  }

	  
	  @Test public void login() throws InterruptedException {
	//driver.findElement(By.xpath("//*[@id=\"app\"]/div/div/div[2]/div/div[1]/div/div[1]")).click();		}  
		  driver.get("https://www.facebook.com/"); 
		  
	  }
	  @AfterClass public void afterTest() {

			driver.quit();

		}

}
