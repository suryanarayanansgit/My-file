package Selinium;

import java.io.File;
import java.net.HttpURLConnection;

//import java.io.IOException;

import java.net.URL;
import java.time.Duration;
import java.util.List;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;

public class Brokenhandle {
	
	public static void main(String [] args) {
	//	ChromeOptions option = new ChromeOptions();
	//	option.addArguments("--headless=new");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("http://www.deadlinkcity.com/");		
	List <WebElement> links=	driver.findElements(By.xpath("//li//a[@href]"));
	
	int Num_Broken_link=0;
	
	for(WebElement exlinks:links)
	{
		String link_str=exlinks.getAttribute("href");
	//	System.out.println(link_str);
		try {
		
			
			URL url_link=new URL(link_str); // converting the string into URL 
			HttpURLConnection con = (HttpURLConnection) url_link.openConnection(); //open connection is connect the url into server 
			con.connect(); //connect with server
		
	
		
		if(con.getResponseCode()>=400) 
		{
			
			System.out.println(link_str+"----------------------->"+"broken_link"+con.getResponseMessage());
			Num_Broken_link++;
		}
		
		else {
			System.out.println("----------------------------------->"+"non broken link"+con.getResponseMessage());
		}
		}
		catch(Exception e){
			
		}
		}		
		
	TakesScreenshot ts=  (TakesScreenshot) driver;
	
	File Source=ts.getScreenshotAs(OutputType.FILE);
	
	File target=new File(System.getProperty("user.dir")+"\\screenshots\\imgdeacity.png");
	Source.renameTo(target);
	System.out.println("number of broken links "+ Num_Broken_link);
		
		
}
}
