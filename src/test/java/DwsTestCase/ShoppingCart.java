package DwsTestCase;

import static org.testng.Assert.fail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.UtilityClass.BaseWithoutConfigure;
import com.crm.UtilityClass.DwsBaseClass;
import com.crm.UtilityClass.SeleniumUtility;

public class ShoppingCart extends DwsBaseClass {
@Test(groups = "perform")
public void tc_009() throws InterruptedException {
	System.out.println("iam tc_009");
	WebElement searchfield = driver.findElement(By.id("small-searchterms"));
	searchfield.sendKeys("14.1-inch",Keys.ARROW_DOWN,Keys.ENTER);
	Thread.sleep(2000);
	driver.findElement(By.cssSelector("[value='Add to cart']")).click();
	Thread.sleep(1000);
	driver.findElement(By.className("ico-cart")).click();
	Thread.sleep(1000);
	List<WebElement> laptop14inch = driver.findElements(By.xpath("//a[@class='product-name' and text()='14.1-inch Laptop']"));
	if(laptop14inch.size()>0) {
		System.out.println("Product is added successfull and TestCase pass");
	}
	else {
		SeleniumUtility.screenshotFile(driver,"tc_009");
		fail("Product is not added and TestCase Fail");
	}
}
}
