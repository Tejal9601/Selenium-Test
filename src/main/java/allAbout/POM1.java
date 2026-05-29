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
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class POM1 {
public static void main(String[] args) throws InterruptedException, IOException {
	System.setProperty("webdriver.chrome.driver",  "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	
	//Webdriver methods 
	driver.get("");
driver.getTitle();
driver.getPageSource();
driver.getCurrentUrl();
driver.navigate().to("");
driver.navigate().refresh();
driver.navigate().back();
driver.navigate().forward();
driver.close();
driver.quit();
Thread.sleep(1000);
driver.manage().window().maximize();

//ws 
driver.get("");
String parent = driver.getWindowHandle();
WebElement ele = driver.findElement(By.id(""));
ele.click();
Set<String> allWind = driver.getWindowHandles();
for (String child :allWind) {
	if (!parent.equalsIgnoreCase(child)) {
		driver.switchTo().window(child);
		System.out.println(driver.getTitle());
	}
}
//P&D
Point p= new Point(100,200);
driver.manage().window().setPosition(p);
driver.manage().window().getPosition();
Dimension d = new Dimension(100,200);
driver.manage().window().setSize(d);
driver.manage().window().getSize();

//cookies 
driver.manage().deleteAllCookies();
driver.manage().deleteCookieNamed("");

//Sc
File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
String path="";
File des = new File (path);
FileHandler.copy(src, des);

//I frame
driver.switchTo().frame(0);
driver.switchTo().frame("id");
driver.switchTo().frame("name");
driver.switchTo().frame(driver.findElement(By.id("")));
driver.switchTo().parentFrame();
driver.switchTo().defaultContent();


JavascriptExecutor js =((JavascriptExecutor)driver);
js.executeScript("window.scrollBy(0,200)");
js.executeScript("window.scrollB(0,-300)");
js.executeScript("arguments[0].scrollIntoView(true)", ele);
js.executeScript("argumentsp[0].scrollBy(0,300)",ele);

//DD
WebElement element = driver.findElement(By.name(""));
Select select = new Select (element);
select.selectByIndex(0);
select.selectByValue("");
select.selectByVisibleText("");

//CD
WebElement searchBar = driver.findElement(By.id(""));
searchBar.sendKeys("ind");
List<WebElement> allOpt = driver.findElements(By.xpath(""));
String target ="India";
for (WebElement opt : allOpt) {
	if (opt.getText().contains(target)) {
		opt.click();
		
	}
	
}

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("")));

Wait <WebDriver> waits= new FluentWait<WebDriver>(driver)
.withTimeout(Duration.ofSeconds(20))
.pollingEvery(Duration.ofSeconds(5))
.ignoring(NoSuchElementException.class);



}
public static String getData(String path , String sheet , int row, int col) {
	try {
	FileInputStream fis = new FileInputStream(path);
	Workbook wb = WorkbookFactory.create(fis);
	 return  wb.getSheet(sheet).getRow(row).getCell(col).getStringCellValue();
	}
	catch(Exception e) {
return null;

	}
}
public void getData() {
	String file ="";
	String un = POM1.getData(file, "Sheet1", 0, 0);
	
}
}
