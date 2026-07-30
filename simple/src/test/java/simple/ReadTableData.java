package simple;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class ReadTableData {

	public static void main(String[] args) {
		 WebDriver driver = new FirefoxDriver();

	        driver.get("https://testautomationpractice.blogspot.com/");
	        driver.manage().window().maximize();

	        List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));

	        for(int i = 2; i <= rows.size(); i++) {

	            List<WebElement> cols =
	                    driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr[" + i + "]/td"));

	            for(int j = 1; j <= cols.size(); j++) {

	                String data = driver.findElement(
	                        By.xpath("//table[@name='BookTable']/tbody/tr[" + i + "]/td[" + j + "]"))
	                        .getText();

	                System.out.print(data + "    ");
	            }

	            System.out.println();
	        }

	        driver.quit();
	    }

	}

