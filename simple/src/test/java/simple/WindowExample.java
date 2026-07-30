package simple;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WindowExample {

	public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new FirefoxDriver();

        driver.manage().window().maximize();

        driver.get("https://qaplayground.vercel.app/");
        String parent = driver.getWindowHandle();
        driver.findElement(By.xpath("//button[contains(text(),'Open New Tab')]")).click();
        Set<String> windows = driver.getWindowHandles();
        for(String win : windows) {

            if(!win.equals(parent)) {

                driver.switchTo().window(win);

                System.out.println(driver.getTitle());

                driver.close();
            }
        }

        
        driver.switchTo().window(parent);

        Thread.sleep(2000);

        driver.quit();
    }

	}


