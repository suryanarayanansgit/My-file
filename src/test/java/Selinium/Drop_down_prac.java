package Selinium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop_down_prac {

	
	public static void main(String [] args) {
		WebDriver driver = new ChromeDriver();
		driver.get( "https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//select[@id='country-list']
		
		WebElement drp_dwn=driver.findElement(By.xpath("//select[@id='country-list']"));
		
		Select slt= new Select(drp_dwn);
		//slt.selectByVisibleText("France"); // selecting single element
		
	List <WebElement> options=slt.getOptions(); //get multiple options is similar to find Elements
	
	int st=options.size();
	System.out.println(st);
	for(int i=0;i<=5;i++) {
		WebElement cntry=options.get(i);
		System.out.println(options.get(i).getText());
	}
		
		
		
	}
}
