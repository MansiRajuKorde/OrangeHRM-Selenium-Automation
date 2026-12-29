package OrangeHRM;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import PomClass.Login;


public class orangehrm {

		

		public static void main(String[] args) throws IOException,InterruptedException{
			// TODO Auto-generated method stub
			
			FileInputStream fis=new FileInputStream("./src/test/resources/commonData.properties");
			//
			Properties p=new Properties();
			//
			p.load(fis);
			String BROWSER=p.getProperty("browser");
			String URL=p.getProperty("url");
			String USERNAME=p.getProperty("username");
			String PASSWORD=p.getProperty("password");
			
			//read changing data
			FileInputStream fis2=new FileInputStream("./src/test/resources/ScriptingData.xlsx");
			
			Workbook wb = WorkbookFactory.create(fis2);
			String FIRSTNAME =wb.getSheet("Sheet1").getRow(1).getCell(0).getStringCellValue();
			String MIDDLENAME =wb.getSheet("Sheet1").getRow(1).getCell(1).getStringCellValue();
			String LASTNAME =wb.getSheet("Sheet1").getRow(1).getCell(2).getStringCellValue();
			
			WebDriver driver=null;
			if(BROWSER.equals("chrome")) {
				driver=new ChromeDriver();
			}
			if(BROWSER.equals("edge")) {
				driver=new EdgeDriver();
			}
			if(BROWSER.equals("firefox")) {
				driver=new FirefoxDriver();
			}
			
            driver.manage().window().maximize();
            driver.get(URL);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            //reading webelement
            Login l=new Login(driver);
            l.getun().sendKeys(USERNAME);
            System.out.println("located");
            
            l.getpass().sendKeys(PASSWORD);
            System.out.println("located");
            l.getlog().click();
            
            Thread.sleep(2000);
            driver.findElement(By.xpath("//span[text()='PIM']")).click();
            
            Thread.sleep(2000);
//            driver.findElement(By.xpath("//i[@class='oxi-icon bi-plus oxd-button-icon']")).click();
            driver.findElement(By.xpath("//button[contains(.,'Add')]")).click();
            driver.findElement(By.name("firstName")).click();
            driver.findElement(By.name("firstName")).sendKeys(FIRSTNAME);
            driver.findElement(By.name("middleName")).sendKeys(MIDDLENAME);
            driver.findElement(By.name("lastName")).sendKeys(LASTNAME);
            
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            
            
		}

	}


