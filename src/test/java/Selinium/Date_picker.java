package Selinium;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_picker {
	public static void main(String [] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		//input[@id='datepicker']
		WebElement frame1=driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(frame1);
		WebElement datepic=driver.findElement(By.xpath("//input[@id='datepicker' and @class='hasDatepicker']"));
		datepic.click();
		//datepic.sendKeys("05/04/2025");
		
		//selct the month and year using date picker 
		// select july month 2025 14 is the day
		
		Scanner scan =new Scanner (System.in);
		
		System.out.println("Enter the year ");
		String year=scan.nextLine();
		System.out.println("Enter the month from January to December");
		String month=scan.nextLine();
		System.out.println("Enter the date");
		String date=scan.nextLine();
		
		String curent_mon=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		String Current_year=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();

		int yc=Integer.parseInt(Current_year);
		int yy=Integer.parseInt(year);
		
		if(yy>=yc) {
		boolean act=true;
		
		while(act)
		{	
			
		String mon=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		System.out.println(mon);
		String yea=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
		System.out.println(yea);
			
			if((month.equals(mon)) && (year.equals(yea))) 
			{
				List<WebElement> row=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr"));
				int row1=row.size();
				System.out.println(row1);
				List <WebElement> col=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr[1]//td"));
				int col1=col.size();
				System.out.println(col1);
				for(int r=2;r<=row1;r++) {
					for(int c=1;c<=col1;c++) {
						String dat=driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr["+r+"]//td["+c+"]")).getText();

						if(date.equals(dat)) {
							WebElement atdat=driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr["+r+"]//td["+c+"]"));
							atdat.click();
							System.out.println("your entered date in date picker is  "+date+"-"+month+"-"+year);
							break;
							//act =false;
						}
					}
				}
				
			}
		
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
				
			
		}
	}
	
		
		
		if(yy<yc) {
			boolean act=true;
			
			while(act)
			{	
				
			String mon=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
			System.out.println(mon);
			String yea=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			System.out.println(yea);
				
				if((month.equals(mon)) && (year.equals(yea))) 
				{
					List<WebElement> row=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr"));
					int row1=row.size();
					//System.out.println(row1);
					List <WebElement> col=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tr[1]//td"));
					int col1=col.size();
					//System.out.println(col1);
					for(int r=2;r<=row1;r++) {
						for(int c=1;c<=col1;c++) {
							String dat=driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr["+r+"]//td["+c+"]")).getText();

							if(date.equals(dat)) {
								WebElement atdat=driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//tr["+r+"]//td["+c+"]"));
								atdat.click();
								System.out.println("your entered date in date picker is  "+date+"-"+month+"-"+year);
								break;
								//act =false;
							}
						}
					}
					
				}
			
					driver.findElement(By.xpath("//span[text()='Prev']")).click();
					
				
			}
		}
		
			
		System.out.println("your entered date in date picker is  "+date+"-"+month+"-"+year);
		
	
}
	
	}
	


