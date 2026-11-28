package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Test;

import com.crm.UtilityClass.FileUtility;

public class ReadFromFile {
	public static WebDriver driver=null;
	public static ChromeOptions options=null;
	@Test(enabled = false)
public void fromProperties() throws IOException {
		String browser = FileUtility.fromProperties("browser");
		String url = FileUtility.fromProperties("url");
		String username = FileUtility.fromProperties("username");
		String password = FileUtility.fromProperties("password");
		options=new ChromeOptions();
		options.addArguments("--incognito");
		//testScript
		if(browser.equalsIgnoreCase("chrome")) {
		    driver=new ChromeDriver(options);
		}
		else if (browser.equalsIgnoreCase("firefox")) {
	        driver=new FirefoxDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("safari")) {
			driver=new SafariDriver();
		}
		else {
			driver=new ChromeDriver(options);
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);	
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		System.out.println("Iam Login");
}
	@Test
	public void singleExcelData() throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\SelniumFile\\dwslogin.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		String email1 = sh.getRow(0).getCell(0).toString();
		String pass2 = sh.getRow(1).getCell(1).toString();
		System.out.println(email1);
		System.out.println(pass2);
	}
	@Test
	public void multipleExcelData() throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\SelniumFile\\dwslogin.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int row = sh.getPhysicalNumberOfRows();
		int colom = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println("row size :"+row);
		System.out.println("colom size :"+colom);
		String[][]str=new String[row][colom];
		for (int i = 0; i <row; i++) {
			for (int j = 0; j <colom; j++) {
				str[i][j]=sh.getRow(i).getCell(j).toString();
			}
		}
//read multiple data from str		
		for (int i = 0; i <row; i++) {
			for (int j = 0; j <colom; j++) {
				System.out.println(str[i][j]);
			}
		}
		System.out.println("=======================================");
//read single data from str
		System.out.println(str[0][0]);
		System.out.println(str[0][1]);
		System.out.println(str[1][0]);
		System.out.println(str[1][1]);
		wb.close();
	}
}
