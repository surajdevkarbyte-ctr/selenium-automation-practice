package seleniumDay19;

import java.awt.AWTException;
import java.awt.RenderingHints.Key;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Iterator;

import org.openqa.selenium.chrome.ChromeDriver;

public class AuthencationUSingRobotClass {
		public static void main(String[] args) throws InterruptedException, AWTException {
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/ ");
			
			Thread.sleep(3000);
			
			Robot bot = new Robot ();
			
			
			bot.keyPress(KeyEvent.VK_A);
			
			bot.keyPress(KeyEvent.VK_D);
			
			bot.keyPress(KeyEvent.VK_M);
			
			bot.keyPress(KeyEvent.VK_I);
			
			bot.keyPress(KeyEvent.VK_N);
			
			bot.keyPress(KeyEvent.VK_TAB);
			
			
			bot.keyPress(KeyEvent.VK_A);
			
			bot.keyPress(KeyEvent.VK_D);
			
			bot.keyPress(KeyEvent.VK_M);
			
			bot.keyPress(KeyEvent.VK_I);
			
			bot.keyPress(KeyEvent.VK_N);
			
			
			bot.keyPress(KeyEvent.VK_TAB);
			
			bot.keyPress(KeyEvent.VK_ENTER);
			
		}
}
