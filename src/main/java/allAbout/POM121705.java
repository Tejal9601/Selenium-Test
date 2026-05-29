package allAbout;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class POM121705 {
public static void main(String[] args) throws InterruptedException, IOException {
	System.setProperty("webdriver.chrome.driver",
			"C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	
	//wm 
	driver.get("");
	driver.getTitle();
	driver.getPageSource();
	driver.getCurrentUrl();
	driver.navigate().to("");
	driver.navigate().refresh();
	driver.navigate().back();
	driver.navigate().forward();
	driver.manage().window().maximize();
	Thread.sleep(1000);
	driver.quit();
	driver.close();
	//WS
	driver.get("");
	String parent =driver.getWindowHandle();
	WebElement element = driver.findElement(By.xpath(""));
	element.click();
	Set<String> allWind = driver.getWindowHandles();
	String expected ="";
	for (String child :allWind) {
		if (!parent.equalsIgnoreCase(child)) {
			driver.switchTo().window(child);
			String actual = driver.getTitle();
			Assert.assertEquals(expected,actual,"Window Title is not displaying as expected");
			
		}
	}

	//P&d
	Point p= new Point(100,200);
	driver.manage().window().setPosition(p);
	driver.manage().window().getPosition();
	Dimension d= new Dimension(100,200);
	driver.manage().window().setSize(d);
	driver.manage().window().getSize();
	
	//cookies 
	driver.manage().deleteAllCookies();
	driver.manage().deleteCookieNamed("");
	
	//sc
	File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String path="";
	File des = new File (path);
	FileHandler.copy(src, des);
	//Iframe
	driver.switchTo().frame(0);
	driver.switchTo().frame("id");
	driver.switchTo().frame("name");
	driver.switchTo().frame(element);
	driver.switchTo().parentFrame();
	driver.switchTo().defaultContent();
	//js
	JavascriptExecutor js =((JavascriptExecutor)driver);
	js.executeScript("window.scrollBy(0,300)");
	js.executeScript("window.scrollBy(0,-300)");
	js.executeScript("arguments[0].scrollIntoView(true)", element);
	js.executeScript("arguments[0].click()", element);
	
	//DD
	Select select = new Select (element);
	select.selectByIndex(0);
	select.selectByValue("");
	select.selectByVisibleText("");
	 List<WebElement> allO = select.getAllSelectedOptions();
	
	//Auto Suggestive 
	 WebElement searchBar = driver.findElement(By.xpath("//"));
	 searchBar.sendKeys("");
	 List<WebElement> allOpts=driver.findElements(By.xpath(""));
	 for (WebElement opt:allOpts) {
		 if (opt.getText().contains("")) {
			 opt.click();
			 
		 }
	 }
	//Actions 
	 WebElement source = driver.findElement(By.xpath(""));
	 WebElement target = driver.findElement(By.xpath(""));
	 
	Actions a = new Actions(driver);
	a.clickAndHold(source).moveToElement(target).release().build().perform();
	a.dragAndDropBy(source, 100,200).perform();
	a.dragAndDrop(source, target).perform();
	a.contextClick(element).perform();
	a.doubleClick(element).perform();
	
	//alerts 
	driver.switchTo().alert().accept();
	driver.switchTo().alert().dismiss();
	driver.switchTo().alert().sendKeys("");
	driver.switchTo().alert().getText();
	
	//waits 
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.elementToBeClickable(element));
	
	Wait<WebDriver> waits = new FluentWait<>(driver)
			.withTimeout(Duration.ofSeconds(20))
			.pollingEvery(Duration.ofSeconds(5))
			.ignoring(NoSuchElementException.class);
	
	
	//String methods 
	WebElement checkbox = driver.findElement(By.xpath(""));
System.out.println(	checkbox.isDisplayed());
System.out.println(checkbox.isEnabled());
System.out.println(checkbox.isSelected());

element.getAttribute("value");
//Tabe 

//getAll rows 
List<WebElement> allRows = driver.findElements(By.xpath("//table/tbody/tr"));
List<WebElement> allCol = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
System.out.println(allRows.size());
System.out.println(allCol.size());




}
//fetchDtaa From excel 

public static String getData(String path , String sheet, int row,int col) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(path);
	Workbook wb = WorkbookFactory.create(fis);
	return wb.getSheet(sheet).getRow(row).getCell(col).toString();
}
public void fectData() throws EncryptedDocumentException, IOException {
	String path="";
	String sheet="";
	String un=POM121705.getData(path, sheet, 0, 0);
}
}
