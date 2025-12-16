package interviews;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;//log4j
import org.apache.logging.log4j.Logger; //log4j
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Log_getting_check {
	public static   Logger logger ;


	public static void main(String [] args) {
		
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.meripustak.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		//input[@id='free-solo-2-demo']
		
logger= LogManager.getLogger(Log_getting_check.class);
	
			
      //  logger = LogManager.getLogger(Log_getting_check.class);

		
			
		WebElement Srch=driver.findElement(By.xpath("//input[@id='free-solo-2-demo']"));
logger.trace("------------your book store page is opened -----------------");
		Srch.sendKeys(RandomStringUtils.randomAlphabetic(5));
		
	logger.trace("------random name is entered------------");
		
		WebElement btn_srch=driver.findElement(By.xpath("//button[@id='btnSearch']"));
		btn_srch.click();

	logger.trace("--------------search is clicked------------------");
		
		
	}


	private static Object logManager() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
