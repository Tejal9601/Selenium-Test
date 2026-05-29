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

public class POM9 {
public static void main(String[] args) throws InterruptedException, IOException {
	System.setProperty("webdriver.chrome.driver",
			"C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	//wm 
	driver.get("");
	driver.getCurrentUrl();
	driver.getTitle();
	driver.getPageSource();
	driver.navigate().to("");
	driver.navigate().forward();
	driver.navigate().back();
	driver.navigate().refresh();
	Thread.sleep(1000);
	driver.close();
	driver.quit();
	
	//ws 
	driver.get("");
	String parent = driver.getWindowHandle();
	WebElement ele = driver.findElement(By.id(""));
	ele.click();
	Set<String> allWInd= driver.getWindowHandles();
	String expected ="";
for (String child :allWInd) {
	if (!parent.equalsIgnoreCase(child)) {
		driver.switchTo().window(child);
		String actual = driver.getTitle();
		
		Assert.assertEquals(expected, actual,"Winow title does not matched ");
	}
}
File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
String path="";
File des = new File (path);
FileHandler.copy(src, des);

//P&D
Point p= new Point(100,200);
driver.manage().window().setPosition(p);
driver.manage().window().getPosition();
Dimension d= new Dimension (100,200);
driver.manage().window().setSize(d);
driver.manage().window().getSize();

//cok
driver.manage().deleteAllCookies();
driver.manage().deleteCookieNamed("");

//IF 
driver.switchTo().frame(0);
driver.switchTo().frame("id");
driver.switchTo().frame("name");
driver.switchTo().frame(ele);
driver.switchTo().parentFrame();
driver.switchTo().defaultContent();

//JS
JavascriptExecutor js = ((JavascriptExecutor)driver);
js.executeScript("window.scrollBy(0,300)");
js.executeScript("widow.scrollBy(0,-300)");
js.executeScript("arguements[0]window.scrollBy(0,300)", ele);
js.executeScript("arguments[0].scrollIntoView(true)", ele);


//DD
Select select = new Select(ele);
select.selectByIndex(0);
select.selectByVisibleText("");
select.selectByValue("");


//AutoSu
WebElement search= driver.findElement(By.id(""));
search.sendKeys("");
String targets="";

List<WebElement> allOpt = driver.findElements(By.xpath(""));
for (WebElement opt : allOpt) {
	if (opt.getText().contains(targets)) {
		opt.click();
	}
}
//alert 
driver.switchTo().alert().accept();
driver.switchTo().alert().dismiss();
driver.switchTo().alert().sendKeys("");
driver.switchTo().alert().getText();

//A
Actions action = new Actions(driver);
WebElement source = driver.findElement(By.xpath(""));
WebElement target= driver.findElement(By.xpath(""));
action.clickAndHold(source).moveToElement(target).release().build().perform();
action.dragAndDropBy(source,100,300).perform();
action.dragAndDrop(source,target).perform();
action.doubleClick(ele).perform();
action.contextClick().perform();
//wait 
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
wait.until(ExpectedConditions.elementToBeClickable(ele));

Wait<WebDriver> waits =new FluentWait<WebDriver>(driver)
.withTimeout( Duration.ofSeconds(20))
.pollingEvery(Duration.ofSeconds(5))
.ignoring(NoSuchElementException.class);
}
public static String  getExcelD(String path, String sheet, int row , int col) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(path);
	Workbook wb = WorkbookFactory.create(fis);
	return wb.getSheet(sheet).getRow(row).getCell(col).getStringCellValue();
}
public void getsData() throws EncryptedDocumentException, IOException {
	String path="";
	String un = POM9.getExcelD(path, "Sheet1", 0, 0);
}

}
