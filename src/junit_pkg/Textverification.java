package junit_pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class Textverification {
	
	static String url="https://www.google.com/";

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get(url);
		
		String src=driver.getPageSource();
		if(src.contains("google"))
		{
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		driver.quit();
		


	}

}
