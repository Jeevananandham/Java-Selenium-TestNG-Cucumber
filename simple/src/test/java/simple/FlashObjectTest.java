package simple;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Screen;

public class FlashObjectTest {

	public static void main(String[] args) throws FindFailed {
		WebDriver driver = new FirefoxDriver();

        driver.get("https://example.com");

        Screen screen = new Screen();

        
        screen.click("C:\\Users\\jeeva\\OneDrive\\Pictures\\play.png");

        driver.quit();
	}

}
