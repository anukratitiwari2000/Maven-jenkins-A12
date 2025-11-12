package sample;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class DemoTest {
	@Test(groups="smoke")
	public void case1() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("http://intagram.com/");
		System.out.println("This this demo test");
		
		Thread.sleep(3000);
		driver.quit();
		
	}
	@Test(groups="reg")
	public void case11() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("http://facebook.com/");
		System.out.println("This this new demo test");
		
		Thread.sleep(3000);
		driver.quit();
		
	}

}
