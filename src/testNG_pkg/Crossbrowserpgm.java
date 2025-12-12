package testNG_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowserpgm {
	
	WebDriver driver;
	
	@Parameters("browser")
	@BeforeTest
	public void setup(String browser)
	{
		if (browser.equalsIgnoreCase("chrome"))
				{
			driver=new ChromeDriver();
			System.out.println("chrome browser loaded succesfully");
				}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
			System.out.println("fire fox browser loaded succesfully");
		}
		else
		{
			driver=new InternetExplorerDriver();
			System.out.println("internetExplorere browser loaded succesfully");
		}
	}
	
	@Test
	public void dis()
	{
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}
	

}
