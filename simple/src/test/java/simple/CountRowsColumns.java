package simple;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CountRowsColumns {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        
        List<WebElement> rows =
                driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr"));

        System.out.println("Total Rows: " + rows.size());

        // Count Columns
        List<WebElement> cols =
                driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr[1]/th"));

        System.out.println("Total Columns: " + cols.size());

        driver.quit();

	}

}
