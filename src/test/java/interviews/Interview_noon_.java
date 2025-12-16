package interviews;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


/*
 * Get the carousel items from:
 Recommended For You
 Sports shoes under 199 AED
 Top picks in laptops
 Limited time offers
 Bestselling fragrances

You need to create a generic function, this will take the sectionName(String) as an input parameter and will return the collection of all the carousel items text in sorted order only.

You need to keep clicking on the next arrow icon until its disappeared and keep fetching the text of each item in carousel.

Prepare a 3-5 mins of video of your solution and explain your code and show the demo. 
Please push your source code to GIT Repo and share with me at:
naveenanimation20@gmail.com
 */





public class Interview_noon_ {

	public static void main(String [] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.noon.com/uae-en/");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		
WebElement rcmd_ele	=driver.findElement(By.xpath("//div[@id='component-5-1-module-productCarousel-homepage-recommended-for-you-carousel']"));
Thread.sleep(3000);
Actions act = new Actions(driver);
		
act.moveToElement(rcmd_ele).perform();	
/*
JavascriptExecutor js =( JavascriptExecutor)driver;
js.executeScript("window.scollBy(0,500);");
*/


//driver.findElement(By.xpath("//button[@type='button'and text()='Accept All']")).click();
	}
	
	
}
