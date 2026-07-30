package simple;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebElement;
import java.util.*;
public class PrintBookNames {

	public static void main(String[] args) {
		 WebDriver driver = new FirefoxDriver();

	        driver.get("https://testautomationpractice.blogspot.com/");

	        List<WebElement> rows =
	                driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));

	        for(int i = 2; i <= rows.size(); i++) {

	            String bookName = driver.findElement(
	                    By.xpath("//table[@name='BookTable']/tbody/tr[" + i + "]/td[1]"))
	                    .getText();

	            System.out.println(bookName);
	        }

	        driver.quit();
	    }
	}


