package simple;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NavigateMethod {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();

        // Open first website
        driver.get("https://www.google.com");

        Thread.sleep(2000);

        // Open second website
        driver.navigate().to("https://www.amazon.in");

        Thread.sleep(2000);

        // Back
        driver.navigate().back();

        Thread.sleep(2000);

        // Forward
        driver.navigate().forward();

        Thread.sleep(2000);

        // Refresh
        driver.navigate().refresh();

        Thread.sleep(2000);

        driver.quit();

	}

}
