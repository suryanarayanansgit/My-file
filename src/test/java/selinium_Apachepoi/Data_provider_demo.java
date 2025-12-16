package selinium_Apachepoi;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Data_provider_demo {

	public WebDriver driver;
	@BeforeClass
	public void setup() {
		 driver = new ChromeDriver();
		 driver.get("https://tutorialsninja.com/demo/");
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		
	}
	
	@Test(priority=0,dataProvider= "testdata")
	public void login_cred(String gmail,String password) throws Exception {
		int r=0;
		driver.findElement(By.xpath("//a[@title='My Account']//span[text()='My Account']")).click();
		driver.findElement(By.xpath("//li//a[contains(.,'Login')]")).click();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(gmail);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		driver.findElement(By.xpath("//a[@class='list-group-item'and text()='Logout']")).click();
		Thread.sleep(3000);
		TakesScreenshot ts = (TakesScreenshot)driver;
	File Source=	ts.getScreenshotAs(OutputType.FILE);
	File target = new File (System.getProperty("user.dir")+"\\screenshots\\"+r+".png");
		FileUtils.copyFile(Source, target);
		r++;
	}
	
		
		
		

	
	@DataProvider(name="testdata")
	public Object test_data() {
		
	Object	data[][]= {
				{"surya06@gmail.com","12345"},
				{"lakshmi@yahoo.com","Laxmi"},
				{"laksh@yahoo.com","Lakshmi"},
				{"laks@yahoo.com","xyz"},
				{"buji@gmail.com","9876"}
				};
		
		
		
		
		return data;
	}
}
