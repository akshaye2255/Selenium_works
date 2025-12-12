package junit_pkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkcount {
	
	ChromeDriver driver;
	@Before
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
	}
	@Test
	public void login()
	{
		WebElement forget=driver.findElement(By.xpath("//a[contains(text(),'Forgotten password?')]"));
		String link=forget.getDomAttribute("href");
		System.out.println(link);
		
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();
		System.out.println("no of links "+linkcount);
		
		if(linkcount==30)
		{
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
		for(WebElement e:li) {
			String lin=e.getDomAttribute("href");
			String linktext=e.getText();
			System.out.println(lin + "---" + linktext);
		}
		
		
	}
	
	@After
	public void teardown() {
		driver.quit();
	}
	
	

}
