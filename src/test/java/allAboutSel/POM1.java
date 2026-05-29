package allAboutSel;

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
		
	//WebDriver M
		driver.get("");
		driver.getTitle();
		driver.getPageSource();
		driver.getCurrentUrl();
		driver.navigate().to("");
		driver.navigate().forward();
		driver.navigate().back();
		driver.navigate().refresh();
		driver.close();
		driver.quit();
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
	
		//Window switching 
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
	
	
	
	Point p= new Point(100,200);
	driver.manage().window().setPosition(p);
	driver.manage().window().getPosition();
	Dimension d= new Dimension(100,200);
	driver.manage().window().setSize(d);
	driver.manage().window().getSize();
	
	driver.manage().deleteAllCookies();
	driver.manage().deleteCookieNamed("");
	
	File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String path="";
	File des = new File (path);
	FileHandler.copy(src, des);
	
	driver.switchTo().frame(0);
	driver.switchTo().frame("name");
	driver.switchTo().frame("id");
	driver.switchTo().frame(ele);
	driver.switchTo().parentFrame();
	driver.switchTo().defaultContent();
	
	JavascriptExecutor js = ((JavascriptExecutor)driver);
	js.executeScript("window.scrollBy(0,300)");
	js.executeScript("window.scrollBy(0,-300)");
	js.executeScript("arguments[0].scrollBy(0,300)", ele);
	js.executeScript("arguments[0].scrollIntoView(true)",ele);
	
	//DD
	Select select = new Select(ele);
	select.selectByIndex(0);
	select.selectByValue("");
	select.selectByVisibleText("");
	
	//c
	driver.findElement(By.id("")).click();
	driver.findElement(By.name(""));
	
	//Auto Suggestive 
	WebElement search = driver.findElement(By.xpath(""));
	search.sendKeys("");
	List<WebElement> allOpts= driver.findElements(By.xpath(""));
	String target="";
	for (WebElement opt: allOpts) {
		
		if (opt.getText().contains(target)) {
			opt.click();
		}
	}
	
	
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.elementToBeClickable(ele));
	Wait<WebDriver> waits = new FluentWait<WebDriver> (driver)
			.withTimeout(Duration.ofSeconds(30))
			.pollingEvery(Duration.ofSeconds(5))
			.ignoring(NoSuchElementException.class);
	
	
	
	
	}
	public static String  getData(String path, String sheet,int row, int col ) throws EncryptedDocumentException, IOException
	{
		try {
			
		
		FileInputStream fis= new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		return wb.getSheet(sheet).getRow(row).getCell(col).getStringCellValue();
		}
		catch (Exception e) {
			return null;
		}
		
	}
	public void fetchData() throws EncryptedDocumentException, IOException {
		String file="";
		
		String un = POM1.getData(file, "Sheet1", 0, 1);
	}
}
