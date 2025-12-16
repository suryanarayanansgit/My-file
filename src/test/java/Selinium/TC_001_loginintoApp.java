package Selinium;

import java.io.FileReader;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TC_001_loginintoApp {

	WebDriver driver;
	Properties p;
	
	@BeforeClass
	public void Setup() throws Exception {
		
		driver = new ChromeDriver();
		
		
		FileReader file=new FileReader(".//src//test/resources//config.properties");
		p=new Properties();
		p.load(file);
		driver.get(p.getProperty("AppUrl"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
	}
	
	
	
	@Test
	public void Login_opencart() {
		
		WebElement Account_drp=driver.findElement(By.xpath("//span[normalize-space()='My Account']"));
		Account_drp.click();
		WebElement Login_drp=driver.findElement(By.xpath("//a[normalize-space()='Login']"));
		Login_drp.click();
	WebElement 	email=driver.findElement(By.xpath("//input[@id='input-email']"));
		WebElement pass=driver.findElement(By.xpath("//input[@id='input-password']"));
		WebElement login_btn=driver.findElement(By.xpath("//input[@value='Login']"));
		
		
		email.sendKeys(p.getProperty("email"));
		pass.sendKeys(p.getProperty("password"));
		login_btn.click();
		//div[@id="content"]//h2[text()="My Account"]
		
		WebElement My_acc=driver.findElement(By.xpath("//div[@id=\"content\"]//h2[text()=\"My Account\"]"));
		String login_status=My_acc.getText();
		System.out.println(login_status);
	
	
	
	if(login_status.equals("My Account")) {
		Assert.assertTrue(true);
	}
	
}
	
	
	@AfterClass
	public void teardown() {
		driver.close();
	}
	
	
	
	
	
	
	
	
}
