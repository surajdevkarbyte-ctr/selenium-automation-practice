package seleniumDay17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
		public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demo.automationtesting.in/Static.html");
			
			Thread.sleep(5000);
			Actions act = new Actions(driver);
			
			WebElement Source = driver.findElement(By.id("angular"));
			WebElement target = driver.findElement(By.id("droparea"));
			//by using drag and drop
		//	act.dragAndDrop(Source, target).perform();
			
			//by using axis 
			
			// act.dragAndDropBy(Source, 0, 0)
			
			//by using two differret methods
			
			act.clickAndHold(target).release(target);			
			driver.quit();
		}
}
