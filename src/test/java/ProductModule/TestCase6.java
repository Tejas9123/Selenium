package ProductModule;

import static org.testng.Assert.fail;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase6 {
@Test(priority = 0,groups = "functional")
public void indigo() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.goindigo.in/");
	driver.quit();
	fail();

}
@Test(priority = 1,groups = "functional")
public void airIndia() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.airindia.com/");
	driver.quit();
	fail();
}
@Test(priority = 2,groups = "functional")
public void airIndiaExpress() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.airindiaexpress.com/home");
	driver.quit();
	fail();
}
}
