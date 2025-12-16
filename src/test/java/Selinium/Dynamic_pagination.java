package Selinium;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class Dynamic_pagination {
	public static void main(String [] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Actions act =new Actions(driver);
		WebElement table =driver.findElement(By.xpath("//table[@id='productTable']"));
		act.scrollToElement(table).perform();
		
		//table[@id='productTable']//tr[1]//td[2]
		
		List <WebElement> rows=driver.findElements(By.xpath("//table[@id='productTable']//tr"));
		System.out.println("number of rows "+ (rows.size()-1));
		List <WebElement> col= driver.findElements(By.xpath("//table[@id='productTable']//tr[1]//td"));
		System.out.println("colum number is " +col.size());
		
		
		//table[@id='productTable']//tr[1]//td//input[@type='checkbox']
		
		for(int k=1;k<=4;k++) {
			
			driver.findElement(By.xpath("//a[@href='#' and text()="+k+"]")).click();
			for(int r=1;r<=rows.size()-1;r++) {
			for(int c=1;c<=col.size();c++) {
				String str=driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print("\t"+str);
			//	if((str=="Smartphone")||(str=="Tablet")||(str=="Television")||(str=="Router")){
				//	driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]//td[4]//input[@type='checkbox']")).click();
			//	}
			}
			System.out.println();
			
			
		
		}
		}
		
		
		
	}

}
