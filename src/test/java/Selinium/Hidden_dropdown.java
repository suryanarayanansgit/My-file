package Selinium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class Hidden_dropdown {
	
	public static void main(String[]args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		//a[@class='oxd-main-menu-item active']
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Actions act= new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath("//span[text()='PIM']"))).click().perform();

		// single element
		List <WebElement>op=driver.findElements(By.xpath("///div[@class='oxd-select-option']"));
		
		for(WebElement opt:op) {
			
			System.out.println(opt.getText());
			
		}
		
		//div[@class='oxd-select-option']
	}
	
	

}
