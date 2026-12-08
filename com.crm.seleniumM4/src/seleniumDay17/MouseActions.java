package seleniumDay17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.myntra.com/");
		Thread.sleep(3000);
		
		Actions act = new Actions(driver);
		
		WebElement genz = driver.findElement(By.xpath("//a[text()='Genz' and @data-group='genz']"));
		Thread.sleep(3000);
		act.moveToElement(genz).perform();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='T-shirts Under ₹299' and @data-reactid='874']")).click();
		
	}
}
