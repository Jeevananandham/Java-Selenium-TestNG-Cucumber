package Elements;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AllElementTestCases {

		public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new FirefoxDriver();
	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.techlistic.com/p/selenium-practice-form.html");

	        
	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("document.querySelectorAll('iframe').forEach(e=>e.remove());");
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement fname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstname")));
	        fname.sendKeys("Tom");
	        
	        fname.clear();
	        fname.sendKeys("Tom");

	        // Last Name
	        WebElement lname = driver.findElement(By.name("lastname"));
	        lname.clear();
	        lname.sendKeys("Wood");

	        // Gender
	        driver.findElement(By.id("sex-0")).click();

	        // Experience
	        driver.findElement(By.id("exp-4")).click();

	        // Date
	        WebElement date = driver.findElement(By.id("datepicker"));
	        date.clear();
	        date.sendKeys("16-10-2020");

	        // Profession
	        driver.findElement(By.id("profession-1")).click();

	        // Tool
	        driver.findElement(By.id("tool-2")).click();

	        // Scroll properly
	        WebElement submit = driver.findElement(By.id("submit"));
	        js.executeScript("arguments[0].scrollIntoView(true);", submit);

	        // Dropdown
	        Select continent = new Select(driver.findElement(By.id("continents")));
	        continent.selectByVisibleText("Europe");

	        // Multi-select
	        Select commands = new Select(driver.findElement(By.id("selenium_commands")));
	        commands.selectByVisibleText("Browser Commands");

	        // Click using JS (FIX 🔥)
	        js.executeScript("arguments[0].click();", submit);

	        System.out.println("Clicked Submit Button");

	        Thread.sleep(2000);

	        driver.quit();
	}

}
