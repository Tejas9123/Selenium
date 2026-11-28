package ProductModule;

import static org.testng.Assert.fail;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase7 {
@Test(priority = 0,groups = "functional")
public void spicejet() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.spicejet.com/");
	driver.quit();

}

}
