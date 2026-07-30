package simple;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MultipleCheckbox {

	public static void main(String[] args) throws InterruptedException {
		
			WebDriver driver = new FirefoxDriver();

	        driver.manage().window().maximize();

	        driver.get("https://dotesthere.com/");
	        List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@type='checkbox']"));

	        System.out.println("Total Checkboxes: " + checkboxes.size());
	        for(WebElement cb : checkboxes) {

	            if(!cb.isSelected()) {

	                cb.click();
	            }
	        }

	        Thread.sleep(3000);

	        driver.quit();
	    }
	}
	

