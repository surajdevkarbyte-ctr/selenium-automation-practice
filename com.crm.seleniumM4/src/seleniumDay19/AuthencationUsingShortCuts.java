package seleniumDay19;

import org.openqa.selenium.chrome.ChromeDriver;

public class AuthencationUsingShortCuts {
		public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://admin:admin@basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/ ");
			
			//adding username ane password after htpps:// in between username and password is ' : ' after that @  
			
			Thread.sleep(3000);
			
		}
}
