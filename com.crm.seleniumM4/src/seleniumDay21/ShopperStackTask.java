package seleniumDay21;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShopperStackTask {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.shoppersstack.com/");
		
		
		Thread.sleep(2000);
		
		WebDriverWait  wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		
		WebElement login = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("loginBtn")));
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'Create Account')]"))).click();
		
		login.click();
	}
}
