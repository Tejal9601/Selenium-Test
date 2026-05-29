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

public class Sel3 {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver",  "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();

		//WM 
		driver.get("");
		driver.getTitle();
		driver.getPageSource();
		driver.getCurrentUrl();
		driver.navigate().to("");
		driver.navigate().refresh();
		driver.navigate().back();
		driver.navigate().forward();
	driver.quit();
	driver.close();
	Thread.sleep(1000);
	driver.manage().window().maximize();
	
	//WS
	driver.get("");
	String parent = driver.getWindowHandle();
	WebElement element = driver.findElement(By.xpath(""));
	element.click();
	String expected ="";
	Set<String> allWind= driver.getWindowHandles();
	for (String child :allWind) {
		if (!parent.equalsIgnoreCase(child)) {
			driver.switchTo().window(child);
			String actual = driver.getTitle();
			Assert.assertEquals(actual, expected);
			
		}
	}
	//P&d
	Point p= new Point(100,200);
	driver.manage().window().setPosition(p);
	driver.manage().window().getPosition();
	Dimension d= new Dimension(100,200);
	driver.manage().window().setSize(d);
	driver.manage().window().getSize();
	
	//Cookies 
	driver.manage().deleteAllCookies();
	driver.manage().deleteCookieNamed("");
	
	//SC
	File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String path ="";
	File des = new File (path);
	FileHandler.copy(src, des);
	
	
	//Iframe 
	driver.switchTo().frame(0);
	driver.switchTo().frame("name");
	driver.switchTo().frame("id");
	driver.switchTo().frame(element);
	driver.switchTo().defaultContent();
	driver.switchTo().parentFrame();
	//js 
	JavascriptExecutor js =((JavascriptExecutor)driver);
	js.executeScript("window.scrollBy(0,300)" );
	js.executeScript("window.scrollBy(0,-300)");
	js.executeScript("arguments[0].click()", element);
	js.executeScript("arguments[0].scrollIntoVies(true)", element);
	//DD
	Select select= new Select(element);
	select.selectByIndex(0);
	select.selectByValue("");
	select.selectByVisibleText("");
	
	WebElement search = driver.findElement(By.xpath(""));
	search.sendKeys("");
	List<WebElement> allOpts = driver.findElements(By.xpath(""));
	for (WebElement opt:allOpts) {		
		if (opt.getText().contains("")) {
			opt.click();
		}
	}
			
	//Actions
	WebElement source = driver.findElement(By.xpath(""));
	WebElement target = driver.findElement(By.xpath(""));
	Actions a= new Actions(driver);
	a.clickAndHold(source).moveToElement(target).release().build().perform();
	a.dragAndDropBy(source,100,300).perform();
	a.dragAndDrop(source, target).perform();
	a.contextClick(source).perform();
	a.doubleClick().perform();
	a.click().perform();
	
	//alerts 
	driver.switchTo().alert().accept();
	driver.switchTo().alert().dismiss();
	 driver.switchTo().alert().sendKeys("");
	 driver.switchTo().alert().getText();
	//waits 
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.elementToBeClickable(element));
	Wait<WebDriver> waits= new FluentWait<>(driver)
			.withTimeout(Duration.ofSeconds(20))
			.pollingEvery(Duration.ofSeconds(5))
			.ignoring(NoSuchElementException.class);
	//String methods 
	WebElement checkBox = driver.findElement(By.xpath(""));
	System.out.println(checkBox.isDisplayed());
	System.out.println(checkBox.isSelected());
	System.out.println(checkBox.isEnabled());
		checkBox.getAttribute("value");
		//Tab;e 
		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
		System.out.println(rows.size());
		List<WebElement> cells= driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
		System.out.println(cells.size());
	}
public static String getData(String file , String sheet , int row, int col) throws EncryptedDocumentException, IOException {
	FileInputStream fis= new FileInputStream(file);
	Workbook wb = WorkbookFactory.create(fis);
	return wb.getSheet(sheet).getRow(row).getCell(col).toString();
}
public void fetchData() throws EncryptedDocumentException, IOException {
	
	String file ="";
	String sheet="";
	String un = Sel3.getData(file, sheet, 0, 0);
			
}
}
