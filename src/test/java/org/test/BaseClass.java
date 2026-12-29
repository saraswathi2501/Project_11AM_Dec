package org.test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

//import org.apache.poi.ss.usermodel.Cell;
//import org.apache.poi.ss.usermodel.DateUtil;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver;
	public static WebDriver chromeBrowser() {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		return driver;
	}
	public static WebDriver launchBrowser(String browsername) {
		switch(browsername) {
		case "Chrome":
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			break;
		case "Firefox":
			WebDriverManager.firefoxdriver().setup();
			driver=new FirefoxDriver();
			break;
		case "Edge":
			WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
			break;
		default:
				System.err.println("Invalid browser name");
				break;
		}
		return driver;
		}
	public static void maximize() {
		driver.manage().window().maximize();
	}
	
	public static void waitt(int a) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(a));
	}
	
	public static void url(String url) {
		driver.get(url);
	}
	
	public static void sendkey(WebElement e,String val) {
		e.sendKeys(val);
	}
	
	public static void click(WebElement e) {
		e.click();
	}
	
	public static void quit() {
		driver.quit();
	}
	
	public static String currenturl() {
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}
	
	public static String title() {
		String title = driver.getTitle();
		return title;
	}
	
	public static String gettext(WebElement e) {
		String text = e.getText();
		return text;
	}
	
	public static String getattval(WebElement e) {
		String att = e.getAttribute("value");
		return att;
	}
	
	public static void movetoelement(WebElement e) {
		Actions a=new Actions(driver);
		a.moveToElement(e).perform();
	}
	
	public static void draganddrop(WebElement e,WebElement e1) {
		Actions a=new Actions(driver);
		a.dragAndDrop(e, e1).perform();
	}
	
	public static void selectbyindex(WebElement e,int a) {
		Select s=new Select(e);
		s.selectByIndex(a);
	}
	
	public static void refresh() {
		driver.navigate().refresh();
	}
	
//	public static String getData(String fname,String sh,int a,int b) throws IOException {
//		File f=new File("D:\\New\\Maven_Nov_10am\\src\\test\\resources\\"+fname+".xlsx");
//		FileInputStream fi=new FileInputStream(f);
//		Workbook w=new XSSFWorkbook(fi);
//		Sheet s = w.getSheet(sh);
//		Row r = s.getRow(a);
//		Cell c = r.getCell(b);
//		int type = c.getCellType();
//		String value=null;
//		if(type==1) {//1==1 0==1
//			value = c.getStringCellValue();
//		}
//		else {//0
//			if(DateUtil.isCellDateFormatted(c)) {
//				Date dd = c.getDateCellValue();
//				SimpleDateFormat ss=new SimpleDateFormat("dd-MM-yyyy");
//				value = ss.format(dd);
//			}
//			else {
//				double num = c.getNumericCellValue();//8.999
//				long l=(long)num;//8999
//				value = String.valueOf(l);
//			}	
//		}
//		return value;
//	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
