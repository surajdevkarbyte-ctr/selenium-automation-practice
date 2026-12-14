package seleniumDay20;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DwsTask {
		public static void main(String[] args) throws InterruptedException {
           ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/");
			
			String rss = "https://demowebshop.tricentis.com/news/rss/1";
			
			String Googleurl= "https://workspaceupdates.googleblog.com/2023/04/new-community-features-for-google-chat-and-an-update-currents%20.html";
			
			Thread.sleep(2000);
			
			List<WebElement> links = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[1]/div[4]/ul/li/a"));
			
			for (WebElement link : links) {
				link.click();
				String rss2 = driver.getCurrentUrl();
				
				if(rss.equals(rss2)) {
					driver.navigate().back();
				}		
				Thread.sleep(2000);
				
			}
			
			Set<String> WindowHanles = driver.getWindowHandles();
			
			for (String handles : WindowHanles) {
				driver.switchTo().window(handles);
				
				String url = driver.getCurrentUrl();
				
				Thread.sleep(2000);
				
				if(url.contains("workspaceupdates.googleblog.com")){ 
					driver.switchTo().window(handles);
					Thread.sleep(2000);
					driver.findElement(By.xpath("//*[contains(text(),'Join User Studies')]")).click();
				}
				
			}
			
			Set<String> GoogleWindowHAndle = driver.getWindowHandles();
			
			for (String gd : GoogleWindowHAndle) {
                 driver.switchTo().window(gd);
				
				String urls = driver.getCurrentUrl();
				
				if(urls.contains("userresearch.google.com")) {
					driver.switchTo().window(gd);
					driver.findElement(By.xpath("//*[contains(@class,'glue-header__container glue-header__container--cta')]/div/a")).click();
				}
				
				else driver.close();
				
			}
					
					
		}
}	
