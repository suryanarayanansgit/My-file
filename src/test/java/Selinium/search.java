package Selinium;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class search {
	public static void main (String [] args) throws Exception {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.google.co.in/");

		driver.findElement(By.xpath("//textarea[@name='q']")).sendKeys("selena");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List <WebElement> options=driver.findElements(By.xpath("//ul[@jsname='bw4e9b' and @class='G43f7e']//li//div[@role='presentation']//span"));
		
		
		System.out.println(options.size());
		
		for(int i=0;i<options.size()-1;i++) {
			String str=options.get(i).getText();
			System.out.println(str);
			
		}
		
		for(WebElement opt:options) {
			String st1=opt.getText();
			if(st1.equals("selena gomez age")) {
				opt.click();
				Thread.sleep(3000);
			}
		}
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class=\"recaptcha-checkbox-border\" and @role='presentation']")).click();
		
		
		
	}

}
