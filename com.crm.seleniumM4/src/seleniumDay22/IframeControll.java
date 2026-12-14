package seleniumDay22;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IframeControll {
		public static void main(String[] args) throws InterruptedException {
			
			WebDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			driver.get("https://demoapps.qspiders.com/ui?scenario=1");
			
			Thread.sleep(4000);
			
			driver.findElement(By.xpath("//*[contains(@class,'relative flex items-center justify-between  ps-5 pe-2 text-[15px] text-black rounded-')][6]")).click();
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("//*[contains(@class,'pe-1 py-1 font-semibold flex items-center')]")).click();
			Thread.sleep(2000);
			
			  WebElement defaultiframe = driver.findElement(By.xpath("//iframe[contains(@class,'w-full h-96')]"));
			  
			  driver.switchTo().frame(defaultiframe);
			  Thread.sleep(2000);
			  
			  driver.findElement(By.id("username")).sendKeys("Suraj");
			  Thread.sleep(2000);
			  
			  driver.findElement(By.id("password")).sendKeys("Suraj@4905");
			  Thread.sleep(2000);
			  
			  driver.findElement(By.id("submitButton")).click();   
			  Thread.sleep(2000);
			  
			  driver.switchTo().defaultContent();
			  
			  //nested
			  
			  driver.findElement(By.xpath("(//*[contains(@class,'poppins ps-1 pe-3 py-1 font-semibold')])[2]")).click();
			  
			  
			  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(40));
			  
			  wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[contains(@class,'w-full h-96')]")));
			  
			  //  WebElement outer = driver.findElement(By.xpath("//iframe[contains(@class,'w-full h-96')]"));
			    //driver.switchTo().frame(outer);
			   // Thread.sleep(2000);
			  
			  wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//*[contains(@class,'main_form_container')]/div/iframe")));
			    
			 //   WebElement inner = driver.findElement(By.xpath("//*[contains(@class,'main_form_container')]/div/iframe"));
			   // driver.switchTo().frame(inner);
			  //  Thread.sleep(2000);
			    
			    driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
			    Thread.sleep(2000);
			    driver.findElement(By.id("password")).sendKeys("Admin@1234");
			    Thread.sleep(2000);
			    driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
			    Thread.sleep(2000);
			    
			    driver.findElement(By.id("submitButton")).click();
			  
			    driver.switchTo().defaultContent();
			    
			    //Multiple Frames 
			    
			    Thread.sleep(2000);
			    driver.findElement(By.xpath("(//*[contains(@class,'poppins ps-1 pe-3 py-1 font-semibold')])[3]")).click();
			    
			    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("(//*[contains(@class,'w-full h-96')])[1]")));
			    
			    driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");
			    Thread.sleep(2000);
			    driver.findElement(By.id("password")).sendKeys("Admin@1234");
			    Thread.sleep(2000);
			    driver.findElement(By.id("confirm-password")).sendKeys("Admin@1234");
			    Thread.sleep(2000);
			    driver.findElement(By.id("submitButton")).click();
			    
			    driver.switchTo().defaultContent();
			    
			    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("(//*[contains(@class,'w-full h-96')])[2]")));
			    
			    driver.findElement(By.id("username")).sendKeys("SuperAdmin@gmail.com");
			    Thread.sleep(2000);
			    driver.findElement(By.id("password")).sendKeys("SuperAdmin@1234");
			    Thread.sleep(2000);
			    driver.findElement(By.id("submitButton")).click();
			    
			    Thread.sleep(2000);
			    
			    // Nested with multiple i frame 
			    
			    driver.switchTo().defaultContent();
			    
			    driver.findElement(By.xpath("(//*[contains(@class,'poppins ps-1 pe-3 py-1 font-semibold')])[4]")).click();
			    
			    
		}
}
