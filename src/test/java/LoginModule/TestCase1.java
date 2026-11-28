package LoginModule;

import static org.testng.Assert.fail;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase1 {
@Test(priority = 0,groups = "smoke")
public void ducati() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.ducati.com/in/en/bikes/");
	driver.quit();

}
@Test(priority = 1,groups = "smoke")
public void bmw() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.bmw-motorrad.in/en/models/modeloverview.html");
	driver.quit();
}
@Test(priority = 2,groups = "smoke")
public void kawasaki() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.kawasaki-india.com/");
	driver.quit();
}
}
