package junit_pkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm {
	ChromeDriver driver;
	@Before
	public void setup() 
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/aksha/OneDrive/Desktop/Alert.html");

   }
	@Test
	public void alertmthd() throws Exception
	{
		
	WebElement alertbtn=driver.findElement(By.xpath("//input[contains(@type,'button')]"));
	alertbtn.click();
	
	Alert alrt=driver.switchTo().alert();  //switch to alert box
	String text=alrt.getText();
	System.out.println("alert text=" + text);
	Thread.sleep(2000);
    alrt.accept();
		
	driver.findElement(By.xpath("//input[contains(@name,'firstname')]")).sendKeys("abc");
	
	driver.findElement(By.xpath("//input[contains(@name,'lastname')]")).sendKeys("def");
	
	driver.findElement(By.xpath("//input[contains(@value,'Submit')]")).click();
	
	
	
}
}

