package day21;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;

/* 
 TestCase
 ------
 1.Launch Browser(Chrome)
 2.Open URL https://demo.opencart.com/
 3.Validate title should be "LinkedIn: Log In or Sign Up"
 4.Close browser
 
 
 */
public class FirstTestCase {

	public static void main(String[] args) {
		//  1.Launch Browser(Chrome)
		// ChromeDriver driver=new ChromeDriver();
		WebDriver driver=new EdgeDriver();
		
		//  2.Open URL https://demo.opencart.com/
		
		driver.get("https://demo.nopcommerce.com/");
		
		//  3.Validate title should be "LinkedIn: Log In or Sign Up"
		
		String act_title=driver.getTitle();
		if(act_title.equals("nopCommerce demo store"))
				{
			System.out.println("Test Case Pass");
				}
		else
		{
			System.out.println("Test Case Fail");
	
		}
		
		// Close Browser
		//driver.close();
		
		
		
		
		


	}

}
