package baselibrary;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.events.EventFiringWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;

import applicationutility.Applicationutality;
import excelutility.Excelutility;

import io.github.bonigarcia.wdm.WebDriverManager;
import propertyfileutility.Propertyfile;
import screenshotutility.Screenshotutility;

public class Baselibrary implements Excelutility,Applicationutality,Propertyfile,Screenshotutility
{
	
	public static WebDriver driver = null;
	public void launchurl()
	{
		WebDriverManager.chromedriver().setup();
		 driver = new ChromeDriver();
		driver.navigate().to("https://www.testingbaba.com/old/");
		driver.manage().window().maximize();
	}
	
	//@AfterTest
	public void closebrowser()
	{
		driver.quit();
	}

	@Override
	public String getreaddata(int sheetno, int row, int col) 
	{
		String path = "C:\\Users\\Laptop Solution\\eclipse-workspace\\Testingbabaold\\userdata\\data.xlsx";
		String value = "";
		try
		{
			
			FileInputStream fil = new FileInputStream(path);
			XSSFWorkbook wb= new XSSFWorkbook(fil);
			XSSFSheet sheet = wb.getSheetAt(0);
			value = sheet.getRow(row).getCell(col).getStringCellValue();
			
		}
		catch (Exception e) 
		{
			System.out.println("Error in data reading");
		}
		return value;
		
		
	}

	@Override
	public void waitforvisibility(WebElement eee) 
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(eee));
	}

	@Override
	public void waitforclick(WebElement eee) 
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(eee));	
		
	}

	@Override
	public void foralertispresent() 
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(6));
		wait.until(ExpectedConditions.alertIsPresent());
		
		
	}

	@Override
	public String getreaddata(String key) 
	{
		String path="C:\\Users\\Laptop Solution\\eclipse-workspace\\Testingbabaold\\userdata\\config.properties";
		String value="";
		try 
		{
			FileInputStream fil = new FileInputStream(path);
			Properties pro = new Properties();
			pro.load(fil);
			value = pro.getProperty(key);
			
		} 
		catch (Exception e) 
		{
			System.out.println("Error in reading data");
		}
		
		return value;
		
	}

	@Override
	public void getscreenshot(String foldername, String filename) 
	{
		String loc = System.getProperty("user.dir");
		String path = loc + "//screenshot//" + foldername + "//" + filename  +".png";
		try
		{
			EventFiringWebDriver efw = new EventFiringWebDriver(driver);
		    File src =	efw.getScreenshotAs(OutputType.FILE);
		    File des = new File(path);
		    FileUtils.copyFile(src, des);
			
		} catch (Exception e) 
		{
			System.out.println("Error in getting screenshot");
		}
		
		
	}
	
	@AfterMethod
	public void getresultanalysis(ITestResult result)
	{
		String method = result.getMethod().getMethodName();
		if(result.getStatus()== ITestResult.SUCCESS)
		{
			getscreenshot("Pass", method);
		}
		else if(result.getStatus()== ITestResult.FAILURE)
		{
			getscreenshot("fail", method);
		}
	}

	@Override
	public void doubleclick(WebElement eee) 
	{
		Actions act = new Actions(driver);
		act.doubleClick().perform();
		
		
	}

	@Override
	public void rightclick(WebElement eee) 
	{
		Actions act = new Actions(driver);
		act.contextClick().perform();
	}

	@Override
	public void clickme(WebElement eee) 
	{
		Actions act = new Actions(driver);
		act.click().perform();
		
		
	}

	@Override
	public void changetab(int index) 
	{
		
		try 
		{
			Set<String> set = driver.getWindowHandles();
			ArrayList<String> li = new ArrayList<String>(set);
			driver.switchTo().window(li.get(index));
			
			
		} catch (Exception e) 
		{
			
		System.out.println("error in change tab");
		
		}
		
	}

	@Override
	public void uploadfile(String file) 
	{
		try 
		{
			StringSelection sec = new StringSelection(file);
			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
			clipboard.setContents(sec, null);
			
			Robot rob = new Robot();
			
			rob.keyPress(KeyEvent.VK_CONTROL);
			rob.keyPress(KeyEvent.VK_V);
			
			rob.keyRelease(KeyEvent.VK_CONTROL);
			rob.keyRelease(KeyEvent.VK_V);
			
			rob.keyPress(KeyEvent.VK_ENTER);
			rob.keyRelease(KeyEvent.VK_ENTER);
			
			
		} catch (Exception e) 
		{
			System.out.println("error in upload");
		}
		
		
		
	}

	@Override
	public void mousehower(WebElement eee) 
	{
		Actions act = new Actions(driver);
		act.moveToElement(eee).build().perform();
		
		
	}

	@Override
	public void selectbytext(WebElement eee, String text)
	{
		Select sel= new Select(eee);
		sel.selectByVisibleText(text);
			
	}

}
