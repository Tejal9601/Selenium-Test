package seleniumPract;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Pract2 {

	public static void main(String[] args) throws IOException {
System.setProperty("webdriver.chrome.driver",  "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	String parent = driver.getWindowHandle();
	driver.findElement(By.xpath("//button[@id='openwindow']")).click();
	Set<String> allWin = driver.getWindowHandles();
	for (String child:allWin) {
		if (!child.equalsIgnoreCase(parent)) {
			driver.switchTo().window(child);
		System.out.println(driver.getTitle());	
	File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
String path="C:\\Users\\TEJAL.SHINDE\\Pictures\\New folder.png";
File des = new File (path);
FileUtils.copyFile(src, des);
System.out.println("Screen sot saved");
		}
	}
	}

}
