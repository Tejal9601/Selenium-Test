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
import org.openqa.selenium.Alert;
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

public class POM10 {
	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		// Webdriver methods
		driver.get("");
		driver.getTitle();
		driver.getPageSource();
		driver.getCurrentUrl();
		driver.navigate().to("url");
		driver.navigate().back();
		driver.navigate().refresh();
		driver.navigate().forward();
		driver.close();
		driver.quit();
		Thread.sleep(10000);
		driver.manage().window().maximize();

		// ws
		driver.get("");
		String parent = driver.getWindowHandle();
		WebElement ele = driver.findElement(By.xpath(""));
		ele.click();
		Set<String> allWinds = driver.getWindowHandles();
		for (String child : allWinds) {
			if (!parent.equalsIgnoreCase(child)) {
				driver.switchTo().window(child);
				System.out.println(driver.getTitle());

			}
		}
//P&d
		Point p = new Point(100, 300);
		driver.manage().window().setPosition(p);
		driver.manage().window().getPosition();
		Dimension d = new Dimension(100, 300);
		driver.manage().window().setSize(d);
		driver.manage().window().getSize();

//cookies 
		driver.manage().deleteAllCookies();
		driver.manage().deleteCookieNamed("");

//sc 
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String path = "";
		File des = new File(path);
		FileHandler.copy(src, des);

//Iframe 
		driver.switchTo().frame(0);
		driver.switchTo().frame("id");
		driver.switchTo().frame("name");
		driver.switchTo().frame("webelement");
		driver.switchTo().defaultContent();
		driver.switchTo().parentFrame();

		// Javascriptexecutr
		JavascriptExecutor js = ((JavascriptExecutor) driver);
		js.executeScript("window.scrollBy(0,300)");
		js.executeScript("window.scrollBy(0,-300)");
		js.executeScript("Arguments[0].scrollIntoView(true)", ele);
		js.executeScript("Arguments[0].scrollBy(0,300)", ele);
		js.executeScript("arguments[0].click()", ele);

//DD
		Select select = new Select(ele);
		select.selectByIndex(0);
		select.selectByValue("");
		select.selectByVisibleText("");

//custom Dropdown 
		WebElement searchBar = driver.findElement(By.xpath(""));
		searchBar.sendKeys("Ind");
		String toS = "India";
		List<WebElement> allOpt = driver.findElements(By.xpath(""));
		for (WebElement opt : allOpt) {
			if (opt.getText().contains(toS)) {
				opt.click();
			}

		}
		//Action 
		WebElement source = driver.findElement(By.xpath(""));
		WebElement target = driver.findElement(By.xpath(""));
		
				
				
		Actions a = new Actions(driver);
		a.clickAndHold(source).moveToElement(target).release().build().perform();
		a.dragAndDropBy(source, 100,200).perform();
		a.dragAndDrop(source, target).perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		//Alerts 
		driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();
		driver.switchTo().alert().getText();
		driver.switchTo().alert().sendKeys("");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(ele));

		Wait<WebDriver> waits = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);

		//Webelememnt Methods 
		WebElement element = driver.findElement(By.xpath(""));
		if (element.isDisplayed()) {
			System.out.println("Displayed  Prenet in domm");
		}
		
		WebElement element2= driver.findElement(By.xpath(""));
		if (element2.isEnabled()) {
			System.out.println("Enabled");
		}
	String val= 	element2.getAttribute("value");
		System.out.println(val);
		System.out.println(element.getText());
		WebElement checkBox = driver.findElement(By.xpath(""));
System.out.println(		checkBox.isSelected()
);	

//File Uploa d
WebElement fUpload = driver.findElement(By.id("upload"));
fUpload.sendKeys("C:\\Users\\TEJAL.SHINDE\\Downloads\\issues (10).csv");

//table Handling 

//Get all ROWS 
List<WebElement> allRows = driver.findElements(By.xpath("//table/tbody/tr"));
System.out.println(allRows.size());
//Get all columns 
List<WebElement> allCells = driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
System.out.println(allCells.size());

//print full table 
for (int i=1;i<=allRows.size();i++) {
	for (int j=1;j<=allCells.size();j++) {
		String data = driver.findElement(By.xpath("//table/tbody/tr["+ i+"]/td["+ j+ "]")).getText();
		System.out.println(data+ " ");

	}
	System.out.println();
}

WebElement edit = driver.findElement(By.xpath(""));
//Print match 
for (int i=1;i<=allRows.size();i++) {
	for (int j=1;j<=allCells.size();j++) {
		String data = driver.findElement(By.xpath("//table/tbody/tr/["+ i +"]/td["+ j+ "]")).getText();
		if (data.equalsIgnoreCase("ndia")) {
			edit.click();
		}
	}
}
	}
	
	public static String getData(String file, String sheetName, int row , int col ) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(file);
		Workbook wb = WorkbookFactory.create(fis);
		return wb.getSheet(sheetName).getRow(row).getCell(col).toString();
	}
	public void fetchData () throws EncryptedDocumentException, IOException {
		String file ="";
		
		String un = POM10.getData(file, "Sheet1", 0, 0);
	}
}
/*
 * WebElement Methods (Still missing) 2. File Upload Table Handling 5. Keyboard
 * Actions css
 */