package junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatorspgm2 {
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		WebElement username=driver.findElement(By.id("ulogin"));
		username.sendKeys("abc@gmail.com");
		
		WebElement pass=driver.findElement(By.id("upass"));
		pass.sendKeys("abc123");
		
		WebElement loginbtn=driver.findElement(By.id("sub_logbtn"));
		loginbtn.click();
		
		
	}
	
	
	

}
