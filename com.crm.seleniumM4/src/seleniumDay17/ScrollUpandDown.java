package seleniumDay17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollUpandDown {
		public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(3000);
			
			Actions act = new Actions(driver);
			
			//by using Element
			
			WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
			
			act.scrollToElement(facebook).perform();
			
			Thread.sleep(3000);
			WebElement register = driver.findElement(By.xpath("//a[@class='ico-register']"));
			
			act.scrollToElement(register).perform();
		}
}
