package Selinium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;

public class ChromeOptions_dem0 {
	
	
	public static void main (String [] args) {
		
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--incognito");
		WebDriver driver =new ChromeDriver(op);
		//driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.geeksforgeeks.org/software-testing/difference-between-get-and-navigate-in-selenium/");
		
		
		
		
		
		
	}

}
