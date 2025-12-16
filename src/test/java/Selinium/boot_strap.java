package Selinium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class boot_strap {
	public static void main(String [] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		// click boot strap 
		driver.findElement(By.xpath("//button[contains(@class,'multi') and @type='button']")).click();
	
		// get text for all the text in the options
	//	List <WebElement>opt=driver.findElements(By.xpath("//input[@type='checkbox']"));
/*		System.out.println(opt.size());
		for(WebElement option:opt) {
			if(option.isSelected()) {
	System.out.println("all element is selected");
			}
			else {
				option.click();
			}
			
		}
	*/
		//clicking selective element
		
		//driver.findElement(By.xpath("//input[@type='checkbox' and @value='Java']")).click();
		
		List <WebElement> label =driver.findElements(By.xpath("//label[@class='checkbox']"));
		
		for(WebElement op:label) {
			
			System.out.println(op.getText());
		}
		
		
	}

}
