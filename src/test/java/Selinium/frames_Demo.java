package Selinium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class frames_Demo {
	public static void main(String [] orgs) {
		
		WebDriver  cdriver= new ChromeDriver();
		//cdriver.navigate().To("");
		cdriver.get("https://ui.vision/demo/webtest/frames/");
		cdriver.manage().window().maximize();
		cdriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20, 10));
		//cdriver.switchTo().frame("id1");
		WebElement frame=cdriver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		cdriver.switchTo().frame(frame);
		cdriver.findElement(By.xpath("//input[@type='text' and @name='mytext1'] ")).sendKeys("hello");
	cdriver.switchTo().defaultContent();
	
	WebElement frame3= cdriver.findElement(By.xpath("//frame[@src='frame_3.html']"));
	cdriver.switchTo().frame(frame3);
	WebElement framei=cdriver.findElement(By.xpath("//iframe[@src='https://docs.google.com/forms/d/1yfUq-GO9BEssafd6TvHhf0D6QLDVG3q5InwNE2FFFFQ/viewform?embedded=true']"));
	cdriver.switchTo().frame(framei);
	


	}

}
