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

public class POM11 {
public static void main(String[] args) throws InterruptedException, IOException {
	System.setProperty("webdriver.chrome.driver",
			"C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	//webdriverMethods 
	driver.get("");
	driver.getTitle();
	driver.getCurrentUrl();
	driver.getPageSource();
	driver.navigate().to("");
	driver.navigate().forward();
	driver.navigate().back();
	driver.navigate().refresh();
	driver.manage().window().maximize();
	Thread.sleep(1000);
	driver.quit();
	driver.close();
	
	//ws 
	driver.get("");
	String parent = driver.getWindowHandle();
	WebElement ele = driver.findElement(By.xpath(""));
	ele.click();
	Set<String> allWind= driver.getWindowHandles();
	String expected ="";
	
	for(String child:allWind) {
		if (!parent.equalsIgnoreCase(child)) {
			driver.switchTo().window(child);
			String actual = driver.getTitle();
			Assert.assertEquals(actual, expected,"Title not mached successfully");
		}
	}
	//P&D
	Point p= new Point(100,200);
	driver.manage().window().setPosition(p);
	driver.manage().window().getPosition();
	Dimension d= new Dimension(100,200);
	driver.manage().window().setSize(d);
	
	//cookies 
	driver.manage().deleteAllCookies();
	driver.manage().deleteCookieNamed("");
	//driver.manage().addCookie(null);
	
	//sc 
	File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
String path="";
File des= new File (path);
FileHandler.copy(src, des);

//Iframe 
driver.switchTo().frame(0);
driver.switchTo().frame("id");
driver.switchTo().frame("name");
driver.switchTo().frame(ele);
driver.switchTo().parentFrame();
driver.switchTo().defaultContent();

//JS

JavascriptExecutor js=((JavascriptExecutor)driver);
js.executeScript("window.scrollBy(0,300)");
js.executeScript("arguemnts[0].scrollIntoView(true)",ele );
js.executeScript("arguments[0].scrollBy(0,300)", ele);
js.executeScript("window.scrollBy(0,-300)");
js.executeScript("arguments[0].click()",ele);


//DD
Select select = new Select (ele);
select.selectByIndex(0);
select.selectByValue("");
select.selectByVisibleText("");
 List<WebElement> allOpt = select.getAllSelectedOptions();
 
 //Auto Suggestive 
 WebElement searchBar = driver.findElement(By.xpath("//"));
 searchBar.sendKeys("");
 List<WebElement> allOpts= driver.findElements(By.xpath(""));
 for (WebElement opt:allOpts) {
	 if (opt.getText().contains("")) {
		 opt.click();
	 }
	 
 }
//Action
 WebElement source = driver.findElement(By.xpath("//"));
 WebElement target = driver.findElement(By.xpath("//"));
 Actions a = new Actions(driver);
 a.clickAndHold(source).moveToElement(target).release().build().perform();
 a.dragAndDropBy(source,100,200).perform();
 a.dragAndDrop(source, target).perform();
 a.click(ele).perform();
 a.doubleClick(ele).perform();
 a.contextClick().perform();
 
 //alerts 
 driver.switchTo().alert().accept();
 driver.switchTo().alert().dismiss();
 driver.switchTo().alert().getText();
 driver.switchTo().alert().sendKeys("");
 
 //waits 
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
 
 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
 wait.until(ExpectedConditions.elementToBeClickable(ele));
 
 Wait<WebDriver> waits = new FluentWait<WebDriver>(driver)
		 .withTimeout(Duration.ofSeconds(20))
		 .pollingEvery(Duration.ofSeconds(5))
		 .ignoring(NoSuchElementException.class);


 //Stringbmethis 
 WebElement element = driver.findElement(By.xpath(""));
 if (element.isDisplayed()) {
	 System.out.println("Element is displayed ");
 }
 
 WebElement chb= driver.findElement(By.xpath("//"));
 if(chb.isSelected()) {
	 System.out.println("Checkbox is selected");
 }
 WebElement elem= driver.findElement(By.xpath(""));
 if (elem.isEnabled()) {
	 System.out.println("elem is enabled");
 }
 String val = elem.getAttribute("value");
 System.out.println(val);
 WebElement fUpload = driver.findElement(By.xpath(""));
 String filePath="";
 fUpload.sendKeys(filePath);
 //Table Handling 
 //GetAllRows 
 
	List<WebElement> allRows= 	 driver.findElements(By.xpath("//table/tbody/tr"));
	//Get All columns
	List<WebElement> allCol = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
	System.out.println(allRows.size());
	System.out.println(allCol.size());
 
}
//Fetch Dta from exce; 

public static  String  getData(String sheet, String path, int row, int cell) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(path);
	Workbook wb = WorkbookFactory.create(fis);
	return wb.getSheet(sheet).getRow(row).getCell(cell).toString();
}
public void fetchData() throws EncryptedDocumentException, IOException {
	String path="";
	String un = POM11.getData("Shee1", path, 0, 0);
	
}

}
