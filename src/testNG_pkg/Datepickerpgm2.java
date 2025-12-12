package testNG_pkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datepickerpgm2 {
ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void datepicker() throws Exception
	{
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[1]")).click();

	    datepickermethod("December 2025", "23");   //exp month & yr
	}

	private void datepickermethod(String expmonth, String expdate)
	{
	    while (true)     //Find Month
	    {
	        String month = driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div/div/p[1]")).getText();  //locate month and yr
	        System.out.println("month=" + month);

	        if (month.equals(expmonth))
	        {
	            break;
	        }
	        else
	        {
	            driver.findElement(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/div/i[2]")).click();  //click on the next icon
	        }
	    }
	    //month selected

	    //Select Date
	    List<WebElement> date = driver.findElements(By.xpath("//*[@id=\"root\"]/main/div/div/search/div/div/div/div[1]/div[3]/div[3]/div[2]/div/ul/li/div/div"));

	    for (WebElement d : date)
	    {
	        String datetext = d.getText();
	        if (datetext.equals(expdate))
	        {
	            d.click();
	            System.out.println("Date selected");
	            break;
	        }
	    }
	}

}

