package Selinium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DynamicWebtable {
public static void main (String [] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.get("https://money.rediff.com/gainers/bse/daily/groupalle");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	
	
List<WebElement> column=driver.findElements(By.xpath("//table[@class='dataTable']//tr[1]//td"));
int colum=column.size();
System.out.println("The number of colum in this webtable " +colum);

//table[@class='dataTable']//tr
List<WebElement> row=driver.findElements(By.xpath("//table[@class='dataTable']//tr"));
	int row_=row.size();
	System.out.println("the number of rows present in this webtable "+row_);
	
	
	System.out.println("Company	  Group	   Prev Close (Rs)	  Current Price (Rs)	% Change	 Trade on Dhan");
	
	for(int k=1;k<=3;k++) {
		driver.findElement(By.xpath("//div[contains(@class,'tabs')]["+k+"]")).click();
		String period=driver.findElement(By.xpath("//div[contains(@class,'tabs')]["+k+"]")).getText();
		System.out.println(period);
		Thread.sleep(3000);
		
for(int r=2;r<=30;r++) {
		for(int c=1;c<=colum;c++) {
			if(c==1||c==2||c==5) {
			WebElement str=driver.findElement(By.xpath("//table[@class='dataTable']//tr["+r+"]//td["+c+"]"));
			String st=str.getText();
			System.out.print(st+"\t");
		}
		}
		System.out.println();
	}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//ul[@class='pagination']//*[text()='']
	
	/*WebElement movel=driver.findElement(By.xpath("//table//tr//td//table//tr//td"));
	Actions act=new Actions(driver);
	act.scrollToElement(movel);
	
List <WebElement> col=driver.findElements(By.xpath("//table[@id='example']//tr[1]//td"));
	int col_siz=col.size();
	System.out.println("column number present in the web table "+ col_siz);//6
	//table[@id='example']//tr
List <WebElement> row=driver.findElements(By.xpath("//table[@id='example']//tr"));
System.out.println("row present in webtable  "+(row.size()-1));//3

	
	for(int i=1;i<=4;i++) {
		driver.findElement(By.xpath("//ul[@class='pagination']//*[text()='"+i+"']")).click();
		for(int r=1;r<=row.size()-1;r++) {
			for(int c=1;c<=col_siz;c++) {
				String str=driver.findElement(By.xpath("//table[@id='example']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print("\t"+str);
				
			}
			*/
		//	System.out.println();
			
		}
	

	
	
}

