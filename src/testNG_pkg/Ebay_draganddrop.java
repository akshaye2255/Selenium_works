package testNG_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Ebay_draganddrop {
	
		ChromeDriver driver;

		@BeforeTest
		public void setup() {
		    driver = new ChromeDriver();
		    driver.get("https://webdriveruniversity.com/Actions/index.html");
		}

		@Test
		public void drgdrop() throws InterruptedException {
		    WebElement src = driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		    WebElement des = driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		    Actions act = new Actions(driver);
		    act.dragAndDrop(src, des).perform();
		    Thread.sleep(2000);
		}

		@AfterTest
		public void teardown() {
		    driver.quit();
		}
		


}
