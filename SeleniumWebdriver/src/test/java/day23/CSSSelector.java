package day23;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {

	public static void main(String[] args) {
		// CSS Selectors
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//Tag id tag#id
		//driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("T-shirts");
		//Or
		//driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("T-shirts");
		
		//Tag class tag.class
	//	driver.findElement(By.cssSelector("input#search-box-text")).sendKeys("T-shirts");
	//	driver.findElement(By.cssSelector(".search-box-text")).sendKeys("T-Shirts");
		
		//Tag Attribute tag#Attribute
		//driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("T-shirts");
	    //driver.findElement(By.cssSelector("[placeholder='Search store']")).sendKeys("T-shirts");

		//Tag class attribute
	//	driver.findElement(By.cssSelector("input.search-box-text[name='q']")).sendKeys("T-Shirts");
	//	driver.findElement(By.cssSelector(".search-box-text[name='q']")).sendKeys("T-Shirts");

	
}
}
