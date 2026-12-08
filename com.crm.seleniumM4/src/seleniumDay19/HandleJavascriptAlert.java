package seleniumDay19;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleJavascriptAlert {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector(".button-1.search-box-button")).click();
		
		Thread.sleep(2000);
		
		Alert alt = driver.switchTo().alert();
		
		
		System.out.println("Alert text is :"+alt.getText());
		
		Thread.sleep(2000);
		
		alt.accept();
		
		Thread.sleep(2000);
		
		driver.quit();
		
	}
}
