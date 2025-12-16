package Selinium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Javascrptexecutordemo {
	
	public static void main  (String [] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
		WebDriverWait mywait= new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement ele=driver.findElement(By.xpath("//input[@id='username']"));
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='username']")));
		
		WebElement username=driver.findElement(By.xpath("//input[@id='username']"));
		WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
		//input[@id='username']
		//input[@id='password']
		//button[@id='submit']
		WebElement sub=driver.findElement(By.xpath("//button[@id='submit']"));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].setAttribute('value','student')",username);
		
		js.executeScript("arguments[0].setAttribute('value','Password')",password);
		
		js.executeScript("arguments[0].scrollIntoView()",sub);
		Object y=js.executeScript("return window.pageYOffset ;");
		System.out.println("height of the pointer in the page  "+   y);
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,900)", " ");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)"," ");
		
		
		
		
		
		
	}

}
