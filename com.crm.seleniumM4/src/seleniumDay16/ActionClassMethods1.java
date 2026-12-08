package seleniumDay16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClassMethods1 {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		
		 WebElement selenium = driver.findElement(By.className("dropdown-toggle"));
		 
		 act.click(selenium).perform();
		 Thread.sleep(2000);
		 act.click(selenium).perform();
		 Thread.sleep(2000);
		 WebElement rightclick = driver.findElement(By.xpath("//span[text()='right click me']"));
		 act.contextClick(rightclick).perform();
		 
		 Thread.sleep(2000);
		 
		 driver.navigate().refresh();
		 
		  WebElement dbclick = driver.findElement(By.cssSelector("button[ondblclick='myFunction()']"));
		  
		  act.doubleClick(dbclick).perform();
		  
		  driver.quit();
		 
	}
}


