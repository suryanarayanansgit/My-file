package Selinium;

import java.time.Duration;
import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Staticwebtable {

	public static void main (String[] args) throws Throwable {
		
		WebDriver cdriver = new ChromeDriver();
		cdriver.get("https://testautomationpractice.blogspot.com/");
		cdriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		cdriver.manage().window().maximize();
		
		Actions act= new Actions(cdriver);
		WebElement dr=cdriver.findElement(By.xpath("//table[@name='BookTable']"));
		
		
		Thread.sleep(3000);
		act.scrollToElement(dr).perform();
		/*	
		 List <WebElement> tab=cdriver.findElements(By.xpath("//table[@name='BookTable']//tr//td")); 
		 
		 int size_tab=tab.size();
		 System.out.println(size_tab);
		 // getting size of the webTable 
		 
		 
		 //get the column size
		 List <WebElement> col=cdriver.findElements(By.xpath("//table[@name='BookTable']//tbody//tr//th"));
		 
		 int size1=col.size();
		 System.out.println(size1);
		 
		 for(WebElement co:col)
		 {
			System.out.println(co.getText()); 
		 }
		 System.out.println("--------------------------------------------------------------------------------");
*/
		 
	/*	 // select particular cell data from the row and column
		String str1= cdriver.findElement(By.xpath("//table[@name='BookTable']//tbody//tr[4]//td[3]")).getText();
		System.out.println(str1);
		 System.out.println("--------------------------------------------------------------------------------");
		 
		 // get the data from the table in same format in 
		 
	*/	 
		/* for(int i=0;i<4;i++) {
			 for(int j=0;j<4;j++) {
				 System.out.print(j);
			 }
			 System.out.println();
		 }
		 */
	/*	 
		 for(int row=2;row<=7;row++) {
			 for(int colu=1;colu<=4;colu++) {
				String str3= cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td["+colu+"]")).getText();
				System.out.print(str3 +"\t");
			 }
			System.out.println();
		 }
	*/	 
		/*
		 for(int r=2;r<=7;r++)
			{
				for(int c=1;c<=4;c++)
				{
				String value=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				System.out.print(value+"\t");
				}
				System.out.println();
			}
		 
		 
		 */

		 //geting a single row date based on the date we expected 
		 System.out.println("-------------------------------------------------------------------------------------------------");
	/*	 
		 for(int r=2;r<=7;r++) {
			 for(int c=1;c<=4;c++) {
				 String st1=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
				 if(st1.equals("Master In Selenium")) {
					 for(int j=1;j<=4;j++) {
					String det= cdriver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td["+j+"]")).getText();
					 System.out.println(det);
					 }
					 
				 }
			 }
		 }
		 
		 System.out.println("-------------------------------------------------------------------------------------------------");
		*/ 
		 
		 // print price and subject
		//table[@name='BookTable']//tr[]//td[2]
	/*	
		 
		 for(int row=2;row<=7;row++) {
			
			 
				String det1= cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[2]")).getText();
				if(det1.equals("Mukesh")) {
					String subject=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[3]")).getText();
					String price=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[4]")).getText();
					String Bookname=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[1]")).getText();
					System.out.println("Bookname  "+Bookname +"\t"+ det1);
					System.out.println("Subject  "+ subject);
					System.out.println("Price  "+ price);
					
				}
				
				
				}
		 */
		 
		 
		 //Find the totalamount for books in the web table
	 
		 double sum=0;
		 
		 for(int r=2;r<=7;r++) {
			 String price=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			 System.out.println(price);
			 int amt=Integer.parseInt(price);
			 sum=sum+amt;
			 
			 
		 }
		 
		 System.out.println("Total amount for all the books which is displayed on our web page are"+"\t"+sum);
		 
	
		 
		 
	/*	 
		 // get input from user and compare the arthur name 
		 
		Scanner scan =new Scanner(System.in);
		
		System.out.println(" This are the arthurs the supported and published books with us  ");
		System.out.println("Amit");
		System.out.println("Mukesh");
		System.out.println("Animesh");
		System.out.println("Amod");
		System.out.println("Enter the arthur you want to buy");
		String artur=scan.nextLine();
		
		Thread.sleep(4000);
		
		 for(int row=2;row<=7;row++) {
				
			 
				String det1= cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[2]")).getText();
				if(det1.equals(artur)) {
					String subject=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[3]")).getText();
					String price=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[4]")).getText();
					String Bookname=cdriver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[1]")).getText();
					System.out.println("Bookname  "+Bookname +"\t"+ det1);
					System.out.println("Subject  "+ subject);
					System.out.println("Price  "+ price);
	*/	
			//	}
		 
	//	 }
		 
		 
		 
	//	cdriver.quit();
				
			 
			 
			 
		 }
		 
		 

}
	
	
	

