package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SmapleTest {
	@Test(groups="reg")
	public void case2() throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.zomato.com/");
	System.out.println("This is Sample Test");
	
	Thread.sleep(3000);
	driver.quit();
	
		
	}
	@Test(groups="reg")
	public void case20() {
		System.out.println("This is new Sample Test");
	}

}
