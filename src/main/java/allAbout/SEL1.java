package allAbout;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Set;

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

public class SEL1 {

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
	String expected="";
	Set<String> allWind = driver.getWindowHandles();
	for (String child:allWind) {
		if (!parent.equalsIgnoreCase(child)) {
			driver.switchTo().window(child);
			String actual = driver.getTitle();
			Assert.assertEquals(expected,actual,"Window title is not matched according to expectations");
		}
	}

	
	//P&d
	Point p= new Point(100,200);
	driver.manage().window().setPosition(p);
	driver.manage().window().getPosition();
	Dimension d= new Dimension(100,300);
	driver.manage().window().setSize(d);
	driver.manage().window().getSize();
	
	//cookies
	driver.manage().deleteAllCookies();
	driver.manage().deleteCookieNamed("");
	
	//SC 
	File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String path="";
	File des = new File (path);
	FileHandler.copy(src, des);
	//Iframe 
	driver.switchTo().frame(0);
	driver.switchTo().frame("id");
	driver.switchTo().frame("name");
	driver.switchTo().frame(ele);
	driver.switchTo().parentFrame();
	driver.switchTo().defaultContent();
	
	//Js 
	JavascriptExecutor js =((JavascriptExecutor)driver);
	js.executeScript("window.scrollBy(0,300)");
	js.executeScript("window.scrollBy(0,-300)" );
	js.executeScript("Arguments[0].scrollIntoView(true)",ele);
	js.executeScript("Arguments[0].click()", ele);
	//dd
	Select select = new Select(ele);
	select.selectByIndex(0);
	select.selectByVisibleText("");
	select.selectByValue("");
	
	//AutoSuggestive 
	WebElement searchBar = driver.findElement(By.xpath(""));
	searchBar.sendKeys("");
	List<WebElement> allOpt = driver.findElements(By.xpath(""));
	for (WebElement opt:allOpt) {
		if (opt.getText().contains("")) {
			opt.click();
			
		}
	}
	//Actiosn
	WebElement source = driver.findElement(By.xpath(""));
	WebElement target =driver.findElement(By.xpath(""));
	Actions a= new Actions(driver);
	a.clickAndHold(source).moveToElement(target).release().build().perform();
	a.dragAndDropBy(source,100,200).perform();
	a.dragAndDrop(source, target).perform();
	a.doubleClick(ele);
	a.contextClick(ele);
	a.click();
	
	//alerts
	driver.switchTo().alert().accept();
	driver.switchTo().alert().dismiss();
	driver.switchTo().alert().getText();
	driver.switchTo().alert().sendKeys("");
	
	//waits 
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	wait.until(ExpectedConditions.elementToBeClickable(ele));
	Wait<WebDriver> waits = new FluentWait<>(driver)
			.withTimeout(Duration.ofSeconds(20))
.pollingEvery(Duration.ofSeconds(5))
.ignoring(NoSuchElementException.class);
	waits.until(ExpectedConditions.elementToBeClickable(ele));
	//String method s
	WebElement checkBox = driver.findElement(By.xpath(""));
	System.out.println(checkBox.isDisplayed());
	System.err.println(checkBox.isEnabled());
	System.out.println(checkBox.isSelected());
	
	
	
	//get All rows 
	List<WebElement> allRows = driver.findElements(By.xpath("//table/tbody/tr"));
System.out.println(allRows.size());
List<WebElement> allCells= driver.findElements(By.xpath("//table/tbody/tr[1]/td"));
System.out.println(allCells.size());
	}
	
}
