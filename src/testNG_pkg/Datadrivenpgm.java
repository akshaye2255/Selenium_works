package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadrivenpgm {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement uname=driver.findElement(By.xpath("//*[@id=\"username\"]"));
				uname.sendKeys("student");
		WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
				pass.sendKeys("Password123");
		WebElement submitbtn=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		submitbtn.click();
		
		String expectedurl="https://practicetestautomation.com/logged-in-successfully/";
		String actualurl=driver.getCurrentUrl();
		
		if(expectedurl.equals(actualurl))
		{
			System.out.println("success");
		}
		else
		{
			System.out.println("failed");

		}
		Assert.assertEquals(expectedurl,actualurl);
		System.out.println("login passed");

		
		
	}
	
	

}
