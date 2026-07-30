package simple;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SpecificCell {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();

        driver.get("https://testautomationpractice.blogspot.com/");

        String value = driver.findElement(
                By.xpath("//table[@name='BookTable']/tbody/tr[3]/td[2]"))
                .getText();

        System.out.println(value);

        driver.quit();
    }
	}


