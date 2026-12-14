package seleniumDay20;
import java.util.*;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicCalenderPOpup {

	public static void main(String[] args) throws InterruptedException {
		
		LocalDate date = LocalDate.now();
		System.out.println(date);
		LocalDate plusDate=date.plusDays(365);
		System.out.println(plusDate);
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.agoda.com/en-in/?site_id=1922885&tag=6f147157-60b8-459f-af1a-9935d44970e9&gad_source=1&gad_campaignid=21035020746&gbraid=0AAAAAD-GdVmiqeZsKZQSyeANgP3eD1M-j&gclid=CjwKCAiA8t7YBhB2EiwAzCSaBKPVNTpJs7GFjVLQ5R-49FkluKsVg7sCuNf4zylW6JKceUTcKuktgBoCa44QAvD_BwE&ds=zABg8lxNytrMbJJk");
		Thread.sleep(2000);
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		driver.findElement(By.id("check-in-box")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[@data-selenium-date='"+date+"']")).click();
		Thread.sleep(1000);
		
		for(;;) {
			List <WebElement> afterDate = driver.findElements(By.xpath("//span[@data-selenium-date='"+plusDate+"']"));
			if(afterDate.isEmpty()) {
				driver.findElement(By.xpath("//button[@aria-label='Next Month']")).click();
				
			}
			else {
				afterDate.get(0).click();
				break;
			}
			Thread.sleep(1000);
		}
		Thread.sleep(1000);
		driver.quit();
	}

}

