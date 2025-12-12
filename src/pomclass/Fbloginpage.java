package pomclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Fbloginpage {
		WebDriver driver;
		
		//obj respository without page factory
		
		By fbemail=By.id("email");
		By fbpass=By.id("pass");
		By fblogin=By.name("login");
		
		//constructor - used to get browser details fron test class
		
		public Fbloginpage(WebDriver driver) {
			this.driver=driver;
		}
		public void setvalues(String email,String password)
		{
			//driver.findElement(By.id("email")).sendKeys(email);
			driver.findElement(fbemail).sendKeys(email);
			driver.findElement(fbpass).sendKeys(password);

		}
		
		public void login() {
			driver.findElement(fblogin).click();

		}
		
	}
	
	


