package Selinium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Opencart_demo {
	
	public static void main (String [] args) {
	WebDriver driver =new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	
	
	WebElement myacc_ele=driver.findElement(By.xpath("//a[@title='My Account']//span[text()='My Account']"));

myacc_ele.click();
	
	
	
	
	
	
	
	
	
	
	
	
	}	

	
}