package seleniumDay19;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {
		public static void main(String[] args) throws InterruptedException, AWTException {
ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://demo.automationtesting.in/Alerts.html");
			
			Thread.sleep(5000);
			
			driver.findElement(By.cssSelector(".btn.btn-danger")).click();
			
			Thread.sleep(2000);
			
			 Alert alt = driver.switchTo().alert();
			
			 Thread.sleep(2000);
			 alt.accept();
			 
			 Thread.sleep(2000);
			 
			 driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
			 Thread.sleep(2000);
			 
			// alt.accept();
			// Thread.sleep(2000);
			 
			 driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
			 Thread.sleep(2000);
			 alt.accept();
			 
			 

			 
			 driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
			 Thread.sleep(2000);
			 alt.dismiss();
			 
			 
			 driver.findElement(By.xpath("//a[text()='Alert with Textbox ']")).click();
			 Thread.sleep(2000);
			 
			 WebElement xyz = driver.findElement(By.xpath("//button[text()='click the button to demonstrate the prompt box ']"));
			 Thread.sleep(2000);
			 
			 xyz.click();
			 
			 Thread.sleep(2000);
			 
			 Robot bot = new Robot();
			 
			 bot.keyPress(KeyEvent.VK_S);
			 bot.keyRelease(KeyEvent.VK_S);
			 
			 
			 bot.keyPress(KeyEvent.VK_U);
			 bot.keyRelease(KeyEvent.VK_U);
			 
			 bot.keyPress(KeyEvent.VK_R);
			 bot.keyRelease(KeyEvent.VK_R);
			 
			 bot.keyPress(KeyEvent.VK_A);
			 bot.keyRelease(KeyEvent.VK_A);
			 
			 bot.keyPress(KeyEvent.VK_J);
			 bot.keyRelease(KeyEvent.VK_J);
			 
			 Thread.sleep(2000);
			 
			 bot.keyPress(KeyEvent.VK_ENTER);
			 
			 
			 
			
			
		}
}
