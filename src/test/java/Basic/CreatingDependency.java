package Basic;

import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CreatingDependency {
	@Test(priority = 2,dependsOnMethods = {"hercules","hondaHornet"},alwaysRun = true)
	public void tataNano() {
			System.out.println("Iam Nano");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.carwale.com/tata-cars/nano/");
		driver.quit();
	}
		@Test(priority = 0,timeOut = 3000)
	public void hercules() {
			System.out.println("iam hercules");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://hercules.in/");
		driver.quit();
	}
		@Test(priority = 1)
	public void hondaHornet() {
			System.out.println("Iam Hornet");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.bikewale.com/honda-bikes/cb-hornet/");
		driver.quit();
	}
}
