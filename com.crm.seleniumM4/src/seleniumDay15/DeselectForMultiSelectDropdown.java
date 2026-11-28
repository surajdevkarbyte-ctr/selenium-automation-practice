package seleniumDay15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DeselectForMultiSelectDropdown {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/MCM/Downloads/demo.html");
		Thread.sleep(2000);
		WebElement single = driver.findElement(By.id("multiple_cars"));
		Select st = new Select(single);
		
		
		//select
		st.selectByVisibleText("Audi");
		Thread.sleep(2000);
		st.selectByValue("bmw");
		Thread.sleep(2000);
		st.selectByIndex(3);
		Thread.sleep(2000);
		
		//deselect 
		
		st.deselectByVisibleText("Audi");
		Thread.sleep(2000);
		st.deselectByValue("bmw");
		Thread.sleep(2000);
		st.deselectByIndex(3);
		
		// deselect only works with multi select dropdown  
		
		System.out.println(st.isMultiple()); // true
		
		driver.quit();
		
		
	}	
}
