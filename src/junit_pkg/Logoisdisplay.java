package junit_pkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoisdisplay {
ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	@Test
	public void logomthd()
	{
		WebElement logo=driver.findElement(By.xpath("//img[@title='Rediffmail']"));
		boolean a=logo.isDisplayed();
		System.out.println(a);
				
	}
	
	@Test
	public void radiomthd()
	{
		WebElement radio=driver.findElement(By.xpath("//input[@value='f']"));
		radio.click();
		boolean b=radio.isSelected();
		System.out.println(b);
	}
	
	@Test
	public void checkboxmthd()
	{
		WebElement checkbox=driver.findElement(By.xpath("//input[@class='nomargin']"));
        checkbox.click();
        boolean c=checkbox.isSelected();
        System.out.println(c);
	}
	
	@After
	public void closemthd()
	{
		driver.quit();
	}

}
