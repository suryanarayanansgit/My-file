package Selinium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Practice_selenium {
	
	//this is practice for drop down and webtable we get the ticket status  
	public static void main(String [] args) throws Throwable {
		WebDriver driver= new ChromeDriver();
		driver.navigate().to("https://blazedemo.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement contry=driver.findElement(By.xpath("//select[@name='fromPort' and @class='form-inline']"));
		Select slt=new Select (contry);
		
		slt.selectByVisibleText("Mexico City");
		System.out.println("Mexico City "+"\t"+ "the departure city");
		WebElement disti=driver.findElement(By.xpath("//select[@name='toPort']"));
		disti.click();
		driver.findElement(By.xpath("//option[@value='Berlin']")).click();
		System.out.println(driver.findElement(By.xpath("//option[@value='Berlin']")).getText()+"  is the distination city");
		Thread.sleep(6000);
		
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='submit' and @value='Find Flights']"))).click();
		
		System.out.println(driver.getTitle());		
		double  min=1000.0;
		int min_row = 0;
		
		for(int i=1;i<=5;i++) {
			String price=driver.findElement(By.xpath("//table[@class='table']//tr["+i+"]//td[6]")).getText();
			System.out.println(price);
			String withoutdoller=price.replace("$", "");
			System.out.println(withoutdoller);
			
			Double price_com=Double.parseDouble(withoutdoller);
			
			if(min>price_com) {
				min=price_com;
				//System.out.println(min);
				min_row=i;
				
		}
			
			
		}
		
		System.out.println("the lowest charge from mexico city to berlin"+"\t"+min);
		System.out.println(min_row);
		
		System.out.println("Flight	Airline	  Departs: Mexico City	  Arrives: Berlin");
		for(int i=2;i<=5;i++) {
			String Details=driver.findElement(By.xpath("//table[@class='table']//tr["+min_row+"]//td["+i+"]")).getText();
		
			System.out.print(Details+"\t");

		}
		System.out.println();
		System.out.println("Details of the minimum priced flight "+"\t");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//table[@class='table']//tr["+min_row+"]//td[1]")).click();
		
		
		
		driver.findElement(By.xpath("//input[@id='inputName']")).sendKeys("Surya narayanan");
		driver.findElement(By.xpath("//input[@name='address']")).sendKeys("no 123, 2 block");
		driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Chennai");
		driver.findElement(By.xpath("//input[@id='state']")).sendKeys("Tamilnadu");
		driver.findElement(By.xpath("//input[@id='zipCode']")).sendKeys("2344561");
		WebElement card=driver.findElement(By.xpath("//select[@id='cardType']"));
		Select slt1= new Select(card);
		slt1.selectByVisibleText("Diner's Club");
		driver.findElement(By.xpath("//input[@id='creditCardNumber']")).sendKeys("234456134667");
		
		driver.findElement(By.xpath("//input[@id='creditCardMonth']")).clear();
		driver.findElement(By.xpath("//input[@id='creditCardMonth']")).sendKeys("10");
		driver.findElement(By.xpath("//input[@id='creditCardYear']")).clear();
		driver.findElement(By.xpath("//input[@id='creditCardYear']")).sendKeys("2025");
		
		driver.findElement(By.xpath("//input[@id='nameOnCard']")).sendKeys("surya naryanan");
		driver.findElement(By.xpath("//input[@id='rememberMe']")).click();
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		System.out.println("----------------------------------------------------------------------------------------------------------------------------");
	String res=driver.findElement(By.xpath("//h1")).getText();
	System.out.println(res);
System.out.println("--------------------------------------------------------------------------------------------------------------------------------");

		
		

		

		

		

		
		
		
	}

}
