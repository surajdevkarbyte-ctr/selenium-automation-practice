package seleniumDay19;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.chrome.ChromeDriver;

public class UsingRobotClassToClosePopUP {
		public static void main(String[] args) throws InterruptedException, AWTException {
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://www.easemytrip.com/");
			
			Thread.sleep(4000);
			
			Robot bot = new Robot();
			
			for (int i = 1; i <= 3; i++) {
			    bot.keyPress(KeyEvent.VK_TAB);
			    Thread.sleep(1000);
			    bot.keyRelease(KeyEvent.VK_TAB);
			}
			
			bot.keyPress(KeyEvent.VK_ENTER);
			Thread.sleep(2000);
			
//			bot.keyPress(KeyEvent.VK_TAB);
//			Thread.sleep(2000);
//			
//			bot.keyPress(KeyEvent.VK_TAB);
//			Thread.sleep(2000);
//			
//			bot.keyPress(KeyEvent.VK_TAB);
//			Thread.sleep(2000);
//			
//			bot.keyPress(KeyEvent.VK_ENTER);
//			Thread.sleep(2000);
//			
//			
//			bot.keyRelease(KeyEvent.VK_TAB);
//			Thread.sleep(2000);
//			
//			bot.keyRelease(KeyEvent.VK_ENTER);
//			Thread.sleep(2000);
//			
			
			
		driver.close();
			
			
			
			
			
		}
}
