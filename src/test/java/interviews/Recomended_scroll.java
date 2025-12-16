package interviews;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.List;

public class Recomended_scroll {


	public static void main(String [] args) throws Exception {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
	//	Thread.sleep(5000);
		WebElement ele=driver.findElement(By.xpath("//img[@alt='Sony DualSense Wireless Controller White (PlayStation 5)']"));		
	    Actions act = new Actions(driver);
	    act.moveToElement(ele);
		
	    /*
		
		List <WebElement> carousel =driver.findElements(By.xpath("//div[@class=\"a-section a-spacing-none feed-carousel\"]"));
		for(WebElement c:carousel){
			System.out.println(c.getText());
	*/		
		}
		
	}


	

