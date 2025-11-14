package day24;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathSelectors {

	public static void main(String[] args) {
		// Xpath Selectors
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		//System.out.println(driver.getTitle());
		
		//XPath with single attribute
		//driver.findElement(By.xpath("//input[@id='APjFqb']")).sendKeys("TShirts");
		

		//XPath with multiple attribute
		//driver.findElement(By.xpath("//input[@id='small-searchterms'][@placeholder='Search store']")).sendKeys("T-Shirts");
		
		//XPath with AND OR Operator
		//driver.findElement(By.xpath("//input[@id='small-searchterms' and @placeholder='Search store']")).sendKeys("T-Shirts");
		
		//driver.findElement(By.xpath("//input[@id='small-searchterms' or @placeholder='xyz']")).sendKeys("T-Shirts");
		
		//XPath with text()
		//driver.findElement(By.xpath("//*[text()='Desktops']")).click();
		
		//boolean displaystatus=driver.findElement(By.xpath("//strong[text()='Featured products']")).isDisplayed();
        //System.out.print(displaystatus);
		
		//String value=driver.findElement(By.xpath("//strong[text()='Featured products']")).getText();
        //System.out.print(value);
		
		//Xpath with Contains()
		//driver.findElement(By.xpath("//input[contains(@placeholder,'ear')]")).sendKeys("Tshirt");

		//Xpath with starts-with()
		//driver.findElement(By.xpath("//input[starts-with(@placeholder,'ear')]")).sendKeys("Tshirt");

		//Version 136.0.7103.48 (Official Build) (64-bit)
		//Version: 2023-09 (4.29.0)
		
		//div chained xpath
		//boolean status= driver.findElement(By.xpath("//div[@class='header-logo']/a/img")).isDisplayed();
		//System.out.print(status);


		

	
		
	}

}
