package seleniumDay16;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ReamainingMethods {
		public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("file:///C:/Users/MCM/Downloads/demo.html");
			Thread.sleep(2000);
			WebElement sortby = driver.findElement(By.id("multiple_cars"));
			Thread.sleep(2000);
			Select sel = new Select(sortby);
			Thread.sleep(2000);
			sel.selectByValue("aud");
			Thread.sleep(2000);
			sel.selectByVisibleText("BMW");
			Thread.sleep(2000);
			sel.selectByIndex(3);
			Thread.sleep(2000);
			sel.selectByIndex(4);
			Thread.sleep(2000);
			List<WebElement> slected = sel.getAllSelectedOptions();
			
			for (WebElement select : slected) {
				System.out.println(select.getText());
				Thread.sleep(2000);
			}
			
			Thread.sleep(2000);
			
			WebElement firstselect = sel.getFirstSelectedOption();
			System.out.println("First Selected Option :"+ firstselect);
			
			Thread.sleep(2000);
			
			WebElement wrapped = sel.getWrappedElement();
			
			String ElementValue=wrapped.getAttribute("id");
			Thread.sleep(2000);
			System.out.println(ElementValue);
			
			driver.quit();
		}
}
