package seleniumDay19;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task01 {
		public static void main(String[] args) throws AWTException, InterruptedException {
ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demoapps.qspiders.com/ui?scenario=1");
			
			Thread.sleep(3000);
			
			Robot bot = new Robot();
			
			// Notifications
			
			driver.findElement(By.xpath("//*[contains(text(),'Popups')]")).click();
			Thread.sleep(1000);
			
			driver.findElement(By.xpath("//section[text()='Notifications']")).click();
			
			Thread.sleep(1000);
			
			driver.findElement(By.id("browNotButton")).click();
			Thread.sleep(1000);
			
			bot.keyPress(KeyEvent.VK_TAB);
			bot.keyRelease(KeyEvent.VK_TAB);
			
			bot.keyPress(KeyEvent.VK_TAB);
			bot.keyRelease(KeyEvent.VK_TAB);
			
			bot.keyPress(KeyEvent.VK_TAB);
			bot.keyRelease(KeyEvent.VK_TAB);
			
			Thread.sleep(2000);
			
			bot.keyPress(KeyEvent.VK_ENTER);
			bot.keyRelease(KeyEvent.VK_ENTER);
			
			Thread.sleep(2000);
			
			//Authentication
			
			driver.findElement(By.xpath("//section[text()='Authentication']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.id("AuthLink")).click();
			Thread.sleep(2000);
			
			for(int i = 1; i<=2 ; i++) {
				bot.keyPress(KeyEvent.VK_A);
				bot.keyRelease(KeyEvent.VK_A);
				
				
				bot.keyPress(KeyEvent.VK_D);
				bot.keyRelease(KeyEvent.VK_D);
				
				bot.keyPress(KeyEvent.VK_M);
				bot.keyRelease(KeyEvent.VK_M);
				
				bot.keyPress(KeyEvent.VK_I);
				bot.keyRelease(KeyEvent.VK_I);
				
				bot.keyPress(KeyEvent.VK_N);
				bot.keyRelease(KeyEvent.VK_N);
				
				bot.keyPress(KeyEvent.VK_TAB);
				bot.keyRelease(KeyEvent.VK_TAB);
				
				Thread.sleep(2000);
			}
			
			bot.keyPress(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			bot.keyRelease(KeyEvent.VK_ENTER);
			
			//java script Alert
			
			driver.get("https://demoapps.qspiders.com/ui?scenario=1");
			
			
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//section[contains(text(),'Javascript')]")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//input[@type=\"checkbox\" and @value=\"true\"]")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//button[contains(text(),'Delete')]")).click();
			Thread.sleep(2000);
			
			bot.keyPress(KeyEvent.VK_TAB);
			bot.keyRelease(KeyEvent.VK_TAB);
			Thread.sleep(2000);
			
			bot.keyPress(KeyEvent.VK_ENTER);
			bot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			
			
			driver.findElement(By.xpath("//button[contains(text(),'Delete')]")).click();
			Thread.sleep(2000);
			bot.keyPress(KeyEvent.VK_ENTER);
			bot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			
			// browser windows
			
			driver.get("https://demoapps.qspiders.com/ui?scenario=1");
			
			driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div/aside/div/div[2]/div/ul/div[3]/ul/li[1]/a/section[1]")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//*[contains(text(),'view more')]")).click();
			Thread.sleep(2000);
			
			String whandle = driver.getWindowHandle();
			
			driver.switchTo().window(whandle);
			
			driver.findElement(By.xpath("//*[text()='Add to Cart']")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//*[@id=\"root\"]/section/section/article")).click();
			Thread.sleep(2000);
			
			
			
		}
}
