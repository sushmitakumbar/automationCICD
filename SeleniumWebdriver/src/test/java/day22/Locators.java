package day22;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class Locators {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.guru99.com/");
		driver.manage().window().maximize();
		//Id
		// driver.findElement(By.id("nav-logo-sprites")).isDisplayed();
		
		//Name
		// driver.findElement(By.name("field-keywords")).sendKeys("Play Food");
		
		// LinkText
		//driver.findElement(By.linkText("Jmeter")).click();
		
		//partialLinkText
		//driver.findElement(By.partialLinkText("meter")).click();
		
		//className
		//List<WebElement> headerlinks= driver.findElements(By.className("kt-inside-inner-col"));
		//System.out.print("Total no of links"+headerlinks.size());
		
		//TagName
		//List<WebElement> links=driver.findElements(By.tagName("a"));
		//System.out.print("Total no of links"+links.size());
		
		//img
		List<WebElement> images=driver.findElements(By.tagName("img"));
		System.out.print("Total no of images"+images.size());
		
		


		
		
		

		

		
		
		
		
		

	}

}
