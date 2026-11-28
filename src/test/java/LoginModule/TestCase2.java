package LoginModule;

import static org.testng.Assert.fail;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase2 {
@Test(priority = 0,groups = "smoke")
public void honda() {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.honda2wheelersindia.com/");
	driver.quit();

}

}
