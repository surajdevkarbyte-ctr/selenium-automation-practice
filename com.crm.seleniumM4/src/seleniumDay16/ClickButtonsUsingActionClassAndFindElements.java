package seleniumDay16;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickButtonsUsingActionClassAndFindElements {
		public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demowebshop.tricentis.com/");
			
			Thread.sleep(2000);
			
			Actions act = new Actions(driver);
			
			List<WebElement> buttons = driver.findElements(By.cssSelector("[class='top-menu']>li>a"));
			
			for (WebElement bt: buttons) {
				List<WebElement> button = driver.findElements(By.cssSelector("[class='top-menu']>li>a"));
				act.click(bt).perform();
				Thread.sleep(2000);
				driver.navigate().back();
				System.out.println(bt.getText());
			}
			
			driver.quit();
			
		}
}
