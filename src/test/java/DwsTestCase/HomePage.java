package DwsTestCase;

import static org.testng.Assert.fail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.UtilityClass.BaseWithoutConfigure;
import com.crm.UtilityClass.DwsBaseClass;
import com.crm.UtilityClass.SeleniumUtility;

public class HomePage extends  DwsBaseClass{
@Test
public void tc_003() {
	System.out.println("Iam tc_003");
	WebElement login = driver.findElement(By.className("ico-login"));
	if(login.isDisplayed()) {
		System.out.println("login link is visible And TestCase Pass");
	}
	else {
		SeleniumUtility.screenshotFile(driver,"tc_003");
		fail("Login link is Not Visible And TestCase Fail");
	}
}
}
