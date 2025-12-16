package interviews;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Book_store_interviewQA {
	
		
		public static void main(String [] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
	
		driver.get("https://www.meripustak.com/search");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	WebElement txt_srch	=driver.findElement(By.xpath("//input[@type='text' and @role='combobox']"));
		txt_srch.sendKeys("science");
		driver.findElement(By.xpath("//button[@id='btnSearch']")).click();
		
		List <WebElement> del_prc=driver.findElements(By.xpath("//div[@class='shop-content']//ul[@class='price-list']//li//del"));
		
		//get the original price and discount price
		List <WebElement> dis_prc=driver.findElements(By.xpath("//div[@class='shop-content']//ul[@class='price-list']//li[1]"));
		
		Thread.sleep(5000);
		for(int i=0;i<dis_prc.size()-1;i++) {
			
			System.out.println("Original price :"+del_prc.get(i).getText());
		
			System.out.println("Discount price :"+ dis_prc.get(i).getText());
		}
		
		
		
	//	JavascriptExecutor js = (JavascriptExecutor)driver;
//		js.executeScript("window.scrollBy(0,900)", " ");

		//js.executeScript("window.scrollBy(0,-document.body.scrollHeight)"," ");

/*
		for(WebElement dis:dis_prc) {
			String discountprc=dis.getText();
			System.out.println(discountprc);
		}
	*/	
	}
}
