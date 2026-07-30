package simple;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class RadioButtonExample {

	public static void main(String[] args) {
		WebDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();

        driver.get("https://www.qaplayground.com/practice/forms");

        
        WebElement radio =driver.findElement(By.id("gender-male"));

        radio.click();

        
        System.out.println("Selected: " + radio.isSelected());

        driver.quit();

	}

}
