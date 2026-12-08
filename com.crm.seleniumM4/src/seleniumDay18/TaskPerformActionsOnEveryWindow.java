package seleniumDay18;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TaskPerformActionsOnEveryWindow {
		public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/");
			
			Thread.sleep(2000);
			
			Actions act = new Actions(driver);
			
			act.keyDown(Keys.PAGE_DOWN).perform();
			
			Thread.sleep(2000);
			
			List<WebElement> links = driver.findElements(By.xpath("//a[@target='_blank']"));
			
			for (WebElement link : links) {
				
				link.click();
				Thread.sleep(2000);
			}
			
			String yturl = "https://www.youtube.com/user/nopCommerce";
			
			String Twitter_url = "https://x.com/nopCommerce";
			
			String fb_url = "https://www.facebook.com/nopCommerce";
			
			String Google_url = "https://workspaceupdates.googleblog.com/2023/04/new-community-features-for-google-chat-and-an-update-currents%20.html";
			
			Set<String> childWindowHandles = driver.getWindowHandles();
			
			for (String child : childWindowHandles) {
				driver.switchTo().window(child);
				String expected_url = driver.getCurrentUrl();
				
				if (yturl.equals(expected_url)) {
					Thread.sleep(2000);
					driver.findElement(By.name("search_query")).sendKeys("MR beast",Keys.ENTER);
					Thread.sleep(2000);
				}
				
				
				else if (fb_url.equals(expected_url)) {
					Thread.sleep(2000);
					driver.findElement(By.xpath("//span[text()='Create new account']")).click();
					Thread.sleep(2000);
				}
				
				else if (Twitter_url.equals(expected_url)) {
					Thread.sleep(2000);
					driver.findElement(By.xpath("//span[text()='Log in with username or email']")).click();
					Thread.sleep(2000);
				}
				
				else if (Google_url.equals(expected_url)) {
					Thread.sleep(2000);
					driver.findElement(By.className("header__search")).sendKeys("Gemini",Keys.ENTER);
					Thread.sleep(2000);
				}
				
				
			}
			
			driver.quit();
		}
}
