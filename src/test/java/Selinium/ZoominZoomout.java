package Selinium;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ZoominZoomout {
// for setting an browser in the 70 percent and random percentage zoom level the web page we need javascriptexecutor 
	public static void main(String[] args) throws Throwable {
	
	
	WebDriver driver = new ChromeDriver();	
	driver.get("https://www.flipkart.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Thread.sleep(5000);
	driver.manage().window().minimize();
	Thread.sleep(5000);
	driver.manage().window().maximize();
	Thread.sleep(5000);
	JavascriptExecutor js= (JavascriptExecutor)driver;
	
js.executeScript("document.body.style.zoom='60%'");

//js.executeScript("window.scrollBy(0,document.body.scrollHeight)"," " );
//js.executeScript("window.scrollBy(0,-document.body.scrollHeight)"," ");

Thread.sleep(3000);
js.executeScript("document.body.style.zoom='30%'");




	}


}
