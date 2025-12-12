package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebook_title {
	
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
	}
	
	@Test
	public void titile()
	{
		String exp_title="Facebook – log in or sign up";
		String act_title=driver.getTitle();
		
		System.out.println(act_title);
		
		if(exp_title.equals(act_title))
		{
			System.out.println("title matched");
		}
		else {
			System.out.println("title not matched");
		}
		
	}
	
	@After
	public void teardown() {
		driver.quit();                //to close the browser window
	driver.close();
	}
	
	

}
