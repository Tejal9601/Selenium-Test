package allAbout;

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

public class POM5 {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		SoftAssert soassert = new SoftAssert();
		// WM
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

		// ws
		driver.get("");
		String parent = driver.getWindowHandle();
		WebElement ele = driver.findElement(By.xpath(""));

		ele.click();
		Set<String> allWind = driver.getWindowHandles();
		String expected = "";
		for (String child : allWind) {
			if (!parent.equalsIgnoreCase(child)) {
				driver.switchTo().window(child);
				String actual = driver.getTitle();
				soassert.assertEquals(actual, expected, "Window Title is matched ");
			}
		}
		// P&D
		Point p = new Point(100, 200);
		driver.manage().window().setPosition(p);
		driver.manage().window().getPosition();
		Dimension d = new Dimension(100, 200);
		driver.manage().window().setSize(d);
		driver.manage().window().getSize();

		// Ck
		driver.manage().deleteAllCookies();
		driver.manage().deleteCookieNamed("");

		// SC
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String path = "";
		File des = new File(path);
		FileHandler.copy(src, des);

		// IF
		driver.switchTo().frame(0);
		driver.switchTo().frame("name");
		driver.switchTo().frame("id");
		driver.switchTo().frame(ele);
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();

		// Sc
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		js.executeScript("window.scrollBy(0,300)");
		js.executeScript("window.scrollBy(0,-300)");
		js.executeScript("arguments[0].scrollIntoView(true)", ele);
		js.executeScript("arguments[0].scrollBy(0,300)", ele);

		// dd
		Select select = new Select(ele);
		select.selectByIndex(0);
		select.selectByValue("");
		select.selectByVisibleText("");

		// autoSuu
		WebElement search = driver.findElement(By.xpath(""));
		search.sendKeys("ind");
		List<WebElement> allOpts = driver.findElements(By.xpath(""));
		String target = "";

		for (WebElement opt : allOpts) {
			if (opt.getText().contains(target)) {
				opt.click();
			}
		}
		// AL
		driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
		driver.switchTo().alert().getText();
		driver.switchTo().alert().sendKeys("");

		// D&D
		WebElement source = driver.findElement(By.xpath(""));
		WebElement targets = driver.findElement(By.xpath(""));

		Actions a = new Actions(driver);
		a.clickAndHold(source).moveToElement(targets).release().build().perform();
		a.dragAndDropBy(source, 100, 200).perform();
		a.dragAndDrop(source, targets).perform();
		a.contextClick().perform();
		a.doubleClick().perform();

		// Wiats
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("")));

		Wait<WebDriver> waits = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(20))
				.pollingEvery(Duration.ofSeconds(5)).ignoring(NoSuchElementException.class);

	}
	public static String getData(String path, String sheet, int row, int col) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
	return 	wb.getSheet(sheet).getRow(row).getCell(col).getStringCellValue();
		
	}
	public void getDataFromExcel() throws EncryptedDocumentException, IOException {
		String path="";
		POM5.getData(path, "Sheet1", 0, 1);
	}
}
