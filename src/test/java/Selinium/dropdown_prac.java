package Selinium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdown_prac {
	
	public static void main(String [] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get( "https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		
		
		
		driver.findElement(By.xpath("//select[@name='country']")).click();
		driver.findElement(By.xpath("//select[@name='country']//option[@value='2']")).click();
		String str=driver.findElement(By.xpath("//select[@name='country']//option[@value='2']")).getText();
		System.out.println(str);
	}

}
