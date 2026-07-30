package Elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FindElemetns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver dr=new FirefoxDriver();
		
		dr.get("https://www.flipkart.com");
		
		List<WebElement> links = dr.findElements(By.tagName("a"));
		
		System.out.println("Total links: " + links.size());
		
		List<WebElement> buttons = dr.findElements(By.tagName("button"));

		for(WebElement btn : buttons) {
		    System.out.println(btn.getText());
		}
		

	}

}
