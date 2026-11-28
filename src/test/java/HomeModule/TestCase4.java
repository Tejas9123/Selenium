package HomeModule;

import static org.testng.Assert.fail;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase4 {
@Test(priority = 0,groups = "ui")
public void defender() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.landrover.in/defender/");
	driver.quit();
}
@Test(priority = 1,groups = "ui")
public void ferrari() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.ferrari.com/en-IN");
	driver.quit();
}
@Test(priority = 2,groups = "ui" )
public void rangeRover() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.rangerover.com/en-in/range-rover/");
	driver.quit();
}
}
