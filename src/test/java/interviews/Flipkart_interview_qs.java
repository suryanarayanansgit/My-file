package interviews;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.TakesScreenshot;

public class Flipkart_interview_qs {
	
	public static void main(String [] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	WebElement text_box=driver.findElement(By.xpath("//input[contains(@placeholder,'Search') and @type='text' and @name='q']"));
	
	
	text_box.sendKeys("laptop");
	text_box.click();
	Thread.sleep(4000);
	
	////li[@class='_3D0G9a']
	
	 List <WebElement> drp_sug= driver.findElements(By.xpath("//li[@class='_3D0G9a']"));
	
	
	int list_drp=drp_sug.size();
	System.out.println(list_drp);
	Set <String> lsw=driver.getWindowHandles();
System.out.println(lsw);

String lsw1=driver.getWindowHandle();
System.out.println(lsw1);



//	for(WebElement ls:drp_sug) {
	//	System.out.println(ls.getText());
	//}
	
	//TakesScreenshot ts= (TakesScreenshot)driver;
	Actions act = new Actions(driver);

	
	for(int i=0;i<list_drp;i++) {
	WebElement ele=drp_sug.get(i);
	if(i==list_drp-1) {
		System.out.println(ele.getText());
		
		act.moveToElement(ele).click().perform();
	/*	File source =ts.getScreenshotAs(OutputType.FILE);
		File target= new File (System.getProperty("user.dir")+"\\screenshots\\flip("+i+").png");
		source.renameTo(target);
		*/
	}
	}
	
	/*WebElement last_ele=driver.findElement(By.xpath("//ul[@class='col-12-12 bbjHWC QDWHTu']//li[8]"));
	
	act.moveToElement(last_ele).click().perform();
	*/
	
	
	
	
	
	}

}
