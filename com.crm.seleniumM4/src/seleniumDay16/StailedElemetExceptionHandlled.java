package seleniumDay16;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class StailedElemetExceptionHandlled {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/books");
		Thread.sleep(2000);
		WebElement sortby = driver.findElement(By.id("products-orderby'"));
		Thread.sleep(2000);
		Select sel = new Select (sortby);
		Thread.sleep(2000);
		 List<WebElement> options = sel.getOptions();
		 Thread.sleep(2000);
		 int i = 0;
		 
		 for (WebElement option : options) {
			 sortby = driver.findElement(By.id("products-orderby"));
			 sel = new Select (sortby);
			 sel.selectByIndex(i++);
			 Thread.sleep(2000);
		}
		 
		 driver.close();
		
		
		
		
		
		
		
		
		
	}
}
