package seleniumDay17;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendkeysAction {
		public static void main(String[] args) throws InterruptedException {
ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(3000);
			
			Actions act = new Actions(driver);
			
			//using Element 
			
			WebElement target = driver.findElement(By.id("small-searchterms"));
			
			act.sendKeys(target, "mobile").perform();
			
			//without using element
			
//			act.keyDown(Keys.TAB).perform();
//			Thread.sleep(1000);
//			act.keyDown(Keys.TAB).perform();
//			Thread.sleep(3000);
//			act.keyDown(Keys.TAB).perform();
//			Thread.sleep(3000);
//			act.keyDown(Keys.TAB).perform();
//			Thread.sleep(3000);
//			act.keyDown(Keys.TAB).perform();
//			Thread.sleep(3000);
//			act.keyDown(Keys.TAB).perform();
//			Thread.sleep(3000);
//			act.sendKeys("Computer").perform();
//			Thread.sleep(3000);
//			
			act.keyDown(Keys.ARROW_DOWN).perform();
			Thread.sleep(3000);
			act.keyDown(Keys.ARROW_DOWN).perform();
			Thread.sleep(3000);
			act.keyDown(Keys.ENTER).perform();
			
			driver.quit();
			
		}
}
