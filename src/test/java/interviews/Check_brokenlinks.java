package interviews;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class Check_brokenlinks {
	
	public static int  Brokenlinks=0;
	public static int Workinglinks=0;
	 
	public static void main(String [] args) throws Exception {
		
		ChromeOptions op = new ChromeOptions();
		op.addArguments("--headless");
		WebDriver driver = new ChromeDriver(op);
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		List <WebElement> links=driver.findElements(By.xpath("//a[@href]"));
		System.out.println("No of links "+links.size());
		long Starttime=System.currentTimeMillis();
		ArrayList <String> ls=new ArrayList();

		for(WebElement l:links) {
			
			String url=l.getAttribute("href");
			ls.add(url);
			//System.out.println(url);
			
		checkBorkenLinks(url);
		}
	/*	
		ls.parallelStream().forEach(e -> {
			try {
				checkBorkenLinks(e);
			} catch (MalformedURLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (IOException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		});*/
		
		long EndTime=System.currentTimeMillis();
		System.out.println("Total time consumption to " +"---->"+(EndTime-Starttime));//156969 or 15 sec
// for parallel execution --> 21282 and 2 sec
		
	driver.quit()	;
	//Check_brokenlinks cb = new Check_brokenlinks();
	
	System.out.println("no of broken links are "+ Brokenlinks );
	
	System.out.println("no of working links are "+ Workinglinks );
	
int	Total_num_links=Brokenlinks + Workinglinks;

	}
	
	
	
	
	
	
	// headless is also taking same amount of time 156231 ms - 15 sec





	public static void checkBorkenLinks(String link) throws MalformedURLException,IOException
	{
		
		
		
		try {
		URL urllinks=new URL(link);
		HttpsURLConnection httpurl=(HttpsURLConnection)urllinks.openConnection();
		httpurl.setConnectTimeout(5000);
		httpurl.connect();
	//	System.out.println(httpurl.getResponseCode());
		System.currentTimeMillis();
		if(httpurl.getResponseCode()>=400) {
			System.out.println(httpurl+"---->"+"This is Broken link"+"------>"+httpurl.getResponseCode()+"---->"+httpurl.getResponseMessage());
			 Brokenlinks++;
		}
		else {
			System.out.println(httpurl+"---->"+"This is Correct link"+"------>"+httpurl.getResponseCode()+"---->"+httpurl.getResponseMessage());
			 Workinglinks++;

		}
	}
	
		catch(Exception e) {
			
		}	

		
}

	
	
	
	
	
	}