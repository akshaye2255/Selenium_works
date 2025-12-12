package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Fbloginfact;

public class Fbloginfact_test {
	
WebDriver driver;
	
	@BeforeTest
	public void setup(){
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void testlogin() {
		Fbloginfact ob=new Fbloginfact(driver);
		ob.setvalues("bv@gmail.com","addfg");
		ob.login();
	}

}
