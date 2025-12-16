package Selinium;

import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice_automa_01_27may {
	public static void main(String [] args) {
		
		ChromeOptions option =new ChromeOptions();
		option.addArguments("--incognito=new--");
		WebDriver driver = new ChromeDriver(option);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.id("name")).sendKeys("Surya narayanan");// using id instead of xpath because its faster 
		
		driver.findElement(By.cssSelector("input#email")).sendKeys("fireskullsurya386");// using css selector 
		WebElement ph = driver.findElement(By.xpath("//input[@id='phone' and @type='text'] "));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;// then javascript executor is used for perform operation directly into javascript because all logic script is done by javascript only 
		js.executeScript("arguments[0].setAttribute('value','8288222282')",ph);// javascript used for sendkeys
		
		WebElement scr= driver.findElement(By.xpath("//label[text()='Monday']"));
		
		js.executeScript("arguments[0].scrollIntoView();",scr);
		
		List <WebElement> gender=driver.findElements(By.xpath("//input[@type='radio']"));
		
		String sex="female";
		
		if (sex.equals("male")){
			gender.get(0).click();
		}
		else
			gender.get(1).click();
		
		
		//days to choose 
		//expect saturday and sunday you have to work all the day in the week
		
		List <WebElement>days=driver.findElements(By.xpath("//div[@class='form-check form-check-inline']//input[@type='checkbox']"));
		
		
		for(int i=0;i<=6;i++) {
			WebElement obj_days=days.get(i);
			//System.out.println(obj_days);
			String days_str=obj_days.getAttribute("value");
			System.out.println(days_str);
			if(obj_days.isSelected()) {
				System.out.println(days_str +"is already selected so I am not reselecting it");
			}
			else {
				if(days_str.equals("sunday")||days_str.equals("saturday")) {
					System.out.println("sunday and saturday are weekoff");
				}
				else {
					obj_days.click();				}
			}
			
		}
		
		
		
		
		
		
		
		
		
		
	}

}
