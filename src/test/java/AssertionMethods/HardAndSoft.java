package AssertionMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAndSoft {

	
	@Test
//	public void hard() throws InterruptedException {
//		WebDriver driver=null;
//		//assert null
//		
//		assertNull(driver,"driver has data");
//		System.out.println("driver has null");
//		
//		//Assert equals
//		String name1="java" ,name2="java";
//		System.out.println("equals method");
//		assertEquals(name1,name2);
//		System.out.println("both are equals");
//		
//		String  NotExpecte_url="https://demowebshop.tricentis.com/login";
//		//WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		Thread.sleep(2000);
//		String actual_url = driver.getCurrentUrl();
//		assertEquals(actual_url,NotExpecte_url,"assertion fails due to data mss match");
//		System.out.println("i am in dws page ");
//       //assert true and false 
//	    WebElement good = driver.findElement(By.id("pollanswers-2"));
//	    //positive test case  using assert true 
//	    
//	    assertTrue(!(good.isSelected()),"good is selected");
//	    
//	    System.out.println("good is selected");
//	    good.click();
//	    Thread.sleep(2000);
//	    
//	    assertTrue(good.isSelected(),"good is not selected");
//	    System.out.println("good is selected ");
//	//negative test case using
//	driver.navigate().refresh();
//	good = driver.findElement(By.id("pollanswers-2"));
//	System.out.println("good isnot selected");
//	assertFalse(good.isSelected(),"good");
//	
//	
//	
//	
//	
//	//assertnull 
//	
//	assertNotNull(driver,"driver has  null");
//	System.out.println("driver has data");
//	
//
//		
//	}
		
		//soft assert 
		public void soft() throws InterruptedException {
			WebDriver driver= new ChromeDriver();
		
			SoftAssert ref= new SoftAssert();
		
			//Assert equals
			String name1="java" ,name2="java";
			ref.assertEquals(name1, name2);
			System.out.println("equals method");
			ref.assertEquals(name1,name2);
			System.out.println("both are equals");
			
			String  NotExpecte_url="https://demowebshop.tricentis.com/login";
			//WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			String actual_url = driver.getCurrentUrl();
			ref.assertNotEquals(actual_url,NotExpecte_url,"assertion fails due to data mss match");
			System.out.println("i am in dws page ");
		    ref.assertAll();
		
		
}
}
