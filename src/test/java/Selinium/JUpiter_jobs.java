package Selinium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class JUpiter_jobs {
	public static void main(String [] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://jupitermoney.mynexthire.com/employer/jobs?srccareerspeyJwYWdlVHlwZSI6ImpkIiwiY3ZTb3VyY2UiOiJjYXJlZXJzIiwicmVxSWQiOjYwOSwicmVxdWVzdGVyIjp7ImlkIjoiIiwiY29kZSI6IiIsIm5hbWUiOiIifSwicGFnZSI6ImNhcmVlcnMiLCJidWZpbHRlciI6LTEsImN1c3RvbUZpZWxkcyI6e319");
	WebElement fr=driver.findElement(By.xpath("//iframe[@id='mnhembedded']"));
	driver.switchTo().frame(fr);
	List <WebElement> tb_rows =	driver.findElements(By.xpath("//table[@class='table table-condensed table-hover']//tr"));

	List <WebElement> tb_colms =	driver.findElements(By.xpath("//table[@class='table table-condensed table-hover']//tr[2]//td"));

	
	WebElement clk_nxt=driver.findElement(By.xpath("//a[@class='ng-binding' and @ng-click=\"selectPage(totalPages)\"]"));
	
	/*
	for(WebElement tbc:tb_colms) {
		System.out.println(tbc.getText());
	}
	*/
List <WebElement> ele=driver.findElements(By.xpath("//div//table[@class='table table-condensed table-hover']//tr//td//span")) ;
for(WebElement e:ele)		{	
			System.out.println(e.getText());
		
	}
	
	}
}
