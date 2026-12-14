package seleniumDay20;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MakemytripTask {
		public static void main(String[] args) throws InterruptedException {
ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://www.makemytrip.com/");
			
			Thread.sleep(3000);
			
			Actions act = new Actions(driver);
			
			driver.navigate().refresh();
			
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			
			WebElement from = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fromCity")));
			
			from.click();
			
			driver.findElement(By.xpath("//*[contains(@class,'react-autosuggest__input')]")).sendKeys("pune");
			
			Thread.sleep(2000);			
			act.keyDown(Keys.ARROW_DOWN).perform();
			
			Thread.sleep(2000);
			
			act.keyDown(Keys.ENTER).perform();
			
			driver.findElement(By.xpath("//*[contains(@class,'DayPicker-Day DayPicker-Day--start DayPicker-Day--selected')]")).click();
			
			
		}
}
