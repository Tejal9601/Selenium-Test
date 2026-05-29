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

public class POM3 {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		// WM
		driver.get("");
		driver.getCurrentUrl();
		driver.getTitle();
		driver.getPageSource();
		driver.navigate().to("");
		driver.navigate().refresh();
		driver.navigate().back();
		driver.navigate().forward();
		driver.quit();
		driver.close();
		driver.manage().window().maximize();
		Thread.sleep(1000);

		// WS
		driver.get("");
		String parent = driver.getWindowHandle();
		WebElement ele = driver.findElement(By.xpath(""));
		ele.click();
		Set<String> allWind = driver.getWindowHandles();
		for (String child : allWind) {
			if (!parent.equalsIgnoreCase(child)) {
				driver.switchTo().window(child);
				System.out.println(driver.getTitle());
			}
		}

		// P&D
		Point p = new Point(100, 200);
		driver.manage().window().setPosition(p);
		driver.manage().window().getPosition();
		Dimension d = new Dimension(100, 200);
		driver.manage().window().setSize(d);
		driver.manage().window().getSize();

		// Cookies
		driver.manage().deleteAllCookies();
		driver.manage().deleteCookieNamed("");

		// SC
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String path = "";
		File des = new File(path);
		FileHandler.copy(src, des);

		// IF
		driver.switchTo().frame(0);
		driver.switchTo().frame("namme");
		driver.switchTo().frame("id");
		driver.switchTo().frame(ele);
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();

		// JS
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		js.executeScript("window.scrollBy(0,300)");
		js.executeScript("window.scrollBy(0,-300)");
		js.executeScript("arguments[0].scrollIntoView(true)", ele);
		js.executeScript("arguments[0].scrollBy(0,300)", ele);

		// DD
		Select select = new Select(ele);
		select.selectByIndex(0);
		select.selectByVisibleText("");
		select.selectByValue("");

		// auto suggestive
		WebElement search = driver.findElement(By.xpath(""));
		search.sendKeys("");
		String targets = "";
		List<WebElement> allOpt = driver.findElements(By.xpath(""));
		for (WebElement opt : allOpt) {
			if (opt.getText().contains(targets)) {
				opt.click();
			}
		}
		// Aler
		driver.switchTo().alert().getText();
		driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
		driver.switchTo().alert().sendKeys("");

		//D&D
		Actions a= new Actions(driver);
		WebElement source= driver.findElement(By.xpath(""));
		WebElement target = driver.findElement(By.xpath(""));
		a.clickAndHold(source).moveToElement(target).release().build().perform();
		a.dragAndDropBy(source, 100,300 ).perform();
	a.dragAndDrop(source, target).perform();
	a.contextClick().perform();
	a.doubleClick().perform();
				
		//Waits 
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.elementToBeClickable(ele));
Wait<WebDriver> waits = new FluentWait<WebDriver>(driver)
.withTimeout(Duration.ofSeconds(30))
	.pollingEvery(Duration.ofSeconds(5))
	.ignoring(NoSuchElementException.class);
	
	}
	public static String getData(String path, String sheet, int row , int col) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		return wb.getSheet(sheet).getRow(row).getCell(col).toString();
	}
	public void fetchData() throws EncryptedDocumentException, IOException {
	String file ="";
	
		String un = POM3.getData(file, "Sheet1", 0, 1);
	}
 
}
