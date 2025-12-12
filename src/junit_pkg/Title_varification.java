package junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Title_varification {
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		 driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		
	}
	
	@Test
	public void title()
	{
		String expected_title="Google";
		String actual_title=driver.getTitle();
		
		if(expected_title.equals(actual_title))
		{
			System.out.println("successfull");
		}
		else {
			System.out.println("unsuccessfull");
		}
		
		
	}

}
