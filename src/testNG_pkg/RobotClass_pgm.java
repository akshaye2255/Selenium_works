package testNG_pkg;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.awt.datatransfer.StringSelection;
import java.awt.Toolkit;

public class RobotClass_pgm {
	
ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/word_to_pdf");
		driver.manage().window().maximize();

}
	
	@Test
	public void robotpgm() throws Exception
	{
		WebElement btn=driver.findElement(By.xpath("//*[@id=\"pickfiles\"]"));
		btn.click();
		
		fileUpload("C:\\Users\\aksha\\Downloads\\Laundry booking app.docx");
	}
	public void fileUpload(String p) throws Exception
	{
		StringSelection strSelection=new StringSelection(p);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(strSelection, null);

	    Robot rob = new Robot();
	    rob.delay(3000);

	    
	    rob.keyPress(KeyEvent.VK_CONTROL); // VK-virtual key
	    rob.keyPress(KeyEvent.VK_V);
	    rob.keyRelease(KeyEvent.VK_V);
	    
	    rob.keyRelease(KeyEvent.VK_CONTROL);
  
	    rob.keyPress(KeyEvent.VK_ENTER);
	    rob.keyRelease(KeyEvent.VK_ENTER);
	}
		
	
	
}
