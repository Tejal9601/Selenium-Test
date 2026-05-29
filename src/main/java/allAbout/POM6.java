package allAbout;

import static org.testng.Assert.assertEquals;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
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
import org.testng.asserts.SoftAssert;

public class POM6 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub	
		System.setProperty("webdriver.chrome.driver",
	"C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
WebDriver driver = new ChromeDriver();
SoftAssert asserts = new SoftAssert();
//wm 
driver.get("");
driver.getTitle();
driver.getCurrentUrl();
driver.getPageSource();
driver.navigate().to("");
driver.navigate().refresh();
driver.navigate().back();
driver.navigate().forward();
driver.quit();
driver.close();
driver.manage().window().maximize();

//WS
driver.get("");
String parent = driver.getWindowHandle();

WebElement element = driver.findElement(By.id(""));
element.click();
Set<String> allWind = driver.getWindowHandles();
for (String  child:allWind) {
	if (!parent.equalsIgnoreCase(child)) {
		driver.switchTo().window(child);
		String actual = driver.getTitle();
		String expected ="";
		asserts.assertEquals(false, false);
		asserts.assertAll();
		
	}
}
Point p = new Point(100,200);
driver.manage().window().setPosition(p);
driver.manage().window().getPosition();
Dimension d= new Dimension(100,200);
driver.manage().window().setSize(d);
driver.manage().window().getSize();

driver.manage().deleteAllCookies();
driver.manage().deleteCookieNamed("");

File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
String path ="";
File  des = new File (path);
FileHandler.copy(src, des);

driver.switchTo().frame(0);
driver.switchTo().frame("name");
driver.switchTo().frame("id");
driver.switchTo().frame(element);
driver.switchTo().parentFrame();
driver.switchTo().defaultContent();

JavascriptExecutor js =((JavascriptExecutor)driver);
js.executeScript("window.scrollBy(0,300)");
js.executeScript("window.scrollBy(0,-300)" );
js.executeScript("arguments[0].scrollIntoView(true)", element);
js.executeScript("arguments[0].scrollBy(0,300)", element);

Select select = new Select (element);
select.selectByIndex(0);
select.selectByValue("");
select.selectByVisibleText("");

WebElement search = driver.findElement(By.id(""));
search.sendKeys("");
List<WebElement> allOpts = driver.findElements(By.xpath(""));
String targer="";

for (WebElement opt:allOpts) {
	if(opt.getText().contains(targer)) {
		opt.click();
	}
}
driver.switchTo().alert().accept();
driver.switchTo().alert().dismiss();
driver.switchTo().alert().sendKeys("");
driver.switchTo().alert().getText();

WebElement sourse = driver.findElement(By.xpath(""));
WebElement targ= driver.findElement(By.xpath(""));
Actions a = new Actions(driver);
a.clickAndHold(sourse).moveToElement(targ).release().build().perform();
a.dragAndDropBy(sourse, 100, 20).perform();
a.dragAndDrop(sourse, targ).perform();
a.doubleClick().perform();
a.contextClick(element).perform();

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
wait.until(ExpectedConditions.elementToBeClickable(element));

Wait<WebDriver> waits = new FluentWait<WebDriver>(driver)
.withTimeout(Duration.ofSeconds(20))
.pollingEvery(Duration.ofSeconds(5))
.ignoring(NoSuchElementException.class);
	
	
	
	
	
	
	}
public static String getData(String path, String sheet, int row, int col) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(path);
	Workbook wb = WorkbookFactory.create(fis);
return wb.getSheet(sheet).getRow(row).getCell(col).getStringCellValue();
}


public void fetchData() throws EncryptedDocumentException, IOException {
	String file ="";
	String un = POM6.getData(file, "Sheet1", 0, 0);
}




}