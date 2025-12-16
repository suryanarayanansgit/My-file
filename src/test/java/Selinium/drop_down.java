package Selinium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class drop_down {
	public static void main(String []orgs) {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		WebElement contry=driver.findElement(By.xpath("//select[@id='country']"));		
		
		Select slcty= new Select(contry);
		//pass the drop down element into the select class object 
		
		// slcty.selectByVisibleText("Canada");
		//slcty.selectByValue("germany");
		//slcty.selectByIndex(2);
		
	/*	List <WebElement> option= slcty.getOptions();
		
		for(WebElement opt:option) {
			
			String st=opt.getText();
			if(st.equals("Japan")) {
			System.out.println(opt.getText());
			
				slcty.selectByVisibleText(st);
				System.out.println("your wished contry is selected");
			}
			
		}
		*/
		
		//System.out.println(option.size());
		/*
		for(int i=0;i<option.size();i++) {
			System.out.println(option.get(i).getText());
			
			*/
			
		List <WebElement>opt=slcty.getOptions();
		
		
		for(WebElement option:opt){
			
			String Str3=option.getText();
			System.out.println(Str3);
			
		}
		
		
		
		/*
		Actions act= new Actions(driver);
		WebElement clk=driver.findElement(By.xpath("//input[@id='field1']"));
		act.moveToElement(clk).doubleClick().perform();
		
		*/		
		
	}
}
