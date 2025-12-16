package interviews;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class interview_pre {

	public static void main(String [] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.worldometers.info/world-population/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		int count=0;
	
	while(true)	{
	WebElement crnt_pop =	driver.findElement(By.xpath("//div[@class='text-center text-4xl font-bold text-zinc-500 md:text-6xl']//span[@rel='current_population']"));
	
	String population=crnt_pop.getText();
	System.out.println("Over all population :"+population);
	Thread.sleep(1000);
	
	List <WebElement> today_data=driver.findElements(By.xpath("//div[text()='  Today  ']//parent::div//span[@class='rts-counter text-2xl font-bold']"));
	List <WebElement> Yearly_data=driver.findElements(By.xpath("//div[text()='  This Year  ']//parent::div//span[@class='rts-counter text-2xl font-bold']"));
	
	for(WebElement e:today_data) {
		System.out.println("Todays data's :"+e.getText());
	}
	
	for(WebElement e1:Yearly_data) {
		System.out.println("yearly data : "+e1.getText());
	}
	
	
	
	count++;
		if(count==20)
		{
			break;	
		}
	}
		
		
		
	driver.close();
	
	
	
	}
	
}
