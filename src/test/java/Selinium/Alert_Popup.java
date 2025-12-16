package Selinium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Popup {
	public static void main(String [] args) {
	WebDriver  cdriver= new ChromeDriver();
	//cdriver.navigate().To("");
	cdriver.get("https://the-internet.herokuapp.com/javascript_alerts");
	cdriver.manage().window().maximize();
	cdriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20, 10));
	
	
	WebElement clkele=cdriver.findElement(By.xpath("//button[text()='Click for JS Alert']"));
	System.out.println(clkele.getText());
	clkele.click();
	
	Alert my_alrt = cdriver.switchTo().alert();
	
	//my_alrt.accept();	
	my_alrt.dismiss();
	
	

}
	
}
