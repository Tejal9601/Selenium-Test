package allAbout;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Sel2 {
	public static void main(String[] args) throws InterruptedException {
		
	
	System.setProperty("webdriver.chrome.driver",
			"C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	//WM
	driver.get("");
	driver.getTitle();
	driver.getCurrentUrl();
	driver.getPageSource();
	driver.navigate().to("url");
	driver.navigate().refresh();
	driver.navigate().back();
	driver.navigate().forward();
	Thread.sleep(1000);
	driver.quit();
	driver.close();
	driver.manage().window().maximize();
	
	//ws 
	driver.get("");
	String parent = driver.getWindowHandle();
	WebElement ele = driver.findElement(By.xpath(""));
	ele.click();
	Set<String> allWind = driver.getWindowHandles();
	String expected ="";
	for (String child:allWind) {
		if (!parent.equalsIgnoreCase(child)) {
			driver.switchTo().window(child);
			String actual=driver.getTitle();
			Assert.assertEquals(expected, actual,"Window title is no matched ");
		}}
	
	//
	Point p= new Point(100,200);
	driver.manage().window().setPosition(p);
	
	
	
	
	
	
	
	
	
	
	
	}}
