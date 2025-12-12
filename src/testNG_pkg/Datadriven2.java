package testNG_pkg;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven2 
{
	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void login() throws Exception
	{
		FileInputStream f=new FileInputStream("C:\\Users\\aksha\\Downloads\\Untitled spreadsheet.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(f);
		XSSFSheet sh=wb.getSheet("login");
		int rowcount=sh.getLastRowNum();
		
		for(int i=1;i<=rowcount;i++)
		{
			String username=sh.getRow(i).getCell(0).getStringCellValue();
			String password=sh.getRow(i).getCell(1).getStringCellValue();
			
			System.out.println("username="+ username);
			System.out.println("password="+password);
			
			driver.navigate().refresh();
		
		
			WebElement user=driver.findElement(By.xpath("//*[@id=\"username\"]"));
			user.sendKeys(username);
			WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
			pass.sendKeys(password);
		Thread.sleep(3000);
		WebElement submit=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		submit.click();
		
		
		String expurl="https://practicetestautomation.com/logged-in-successfully/";
		String acturl=driver.getCurrentUrl();
		
		if(expurl.equals(acturl))
		{
			System.out.println("Login successfully");
		}
		else
		{
			System.out.println("Login Failed");
		}
		}
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

}
