package DDT;

import static org.testng.Assert.fail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.UtilityClass.DwsBaseClass;
import com.crm.UtilityClass.SeleniumUtility;

public class SameButDifferent extends DwsBaseClass {
	@DataProvider(name = "products")
	public Object[][] sender1(){
		Object[][] obj=new Object[3][1];
		obj[0][0]="computer";
		obj[1][0]="laptop";
		obj[2][0]="mobile";
		return obj;
	}
	
	@DataProvider(name = "loginCredential")
	public Object[][] sender2(){
		Object[][] obj=new Object[2][2];
		obj[0][0]="manu2305@gmail.com";
		obj[0][1]="manu2305";
		obj[1][0]="mani2305@gmail.com";
		obj[1][1]="mani2305";
		return obj;
	}
	
@Test(dataProvider ="products",enabled = false)
public void singleData(String product) throws InterruptedException {
	driver.findElement(By.id("small-searchterms")).sendKeys(product,Keys.ENTER);
	Thread.sleep(2000);
	List<WebElement> availableProduct = driver.findElements(By.cssSelector("div[class='product-item']"));
	if(availableProduct.size()>0) {
		Reporter.log(product+" product is available",true);
	}
	else {
		SeleniumUtility.screenshotFile(driver, "singleData");
		fail(product+" product is unavailable");
	}
}
@Test(dataProvider ="loginCredential" ,enabled = true)
public void multiple(String username,String password) throws InterruptedException {
	String expected_url ="https://demowebshop.tricentis.com/";
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(username);
	driver.findElement(By.id("Password")).sendKeys(password);
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	Thread.sleep(2000);
	String actaul_url = driver.getCurrentUrl();
	if(actaul_url.equals(expected_url)) {
		driver.findElement(By.className("ico-logout")).click();
		Reporter.log("login is successfull with Valid Credential and No Defect");
	}
	else {
		SeleniumUtility.screenshotFile(driver, "multiple");
		fail("login is unsuccessfull with valid Credential and It is Defect");
	}
}

}
