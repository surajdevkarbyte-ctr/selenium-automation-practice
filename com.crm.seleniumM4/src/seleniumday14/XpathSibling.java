package seleniumday14;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathSibling {
	public static void main(String[] args) throws InterruptedException {
		 ChromeDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 Thread.sleep(2000);
		 driver.get("https://demowebshop.tricentis.com/");
		 Thread.sleep(2000);
		// driver.findElement(By.xpath("//input[@type='submit']/..")).sendKeys("Computer");
		 
		// driver.findElement(By.xpath("(//li[@id='topcartlink']/a/span)[1]")).click();
		 
		 driver.findElement(By.xpath("/html/body/div[4]/div[1]/div[2]/ul[1]/li[5]/a")).click();
		 
		//preceding sibling
		 
		 driver.findElement(By.xpath("(//span[contains(@class,'price')])[2]/../../preceding-sibling::h2/a")).click();
		 
		 Thread.sleep(2000);
		 driver.close();
	}
}
