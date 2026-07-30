package Elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SimpleElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver dr=new FirefoxDriver();
		
		dr.get("https://www.google.com");
		
		WebElement ele=dr.findElement(By.name("q"));
		ele.sendKeys("Actor Jeeva");
		dr.close();

	}

}
