package seleniumPract;

import java.io.File;
import java.io.IOException;
import java.util.Set;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Pract5 {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String parent = driver.getWindowHandle();
File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
String path="C:\\Eclipse Workspace\\SeleniumProject\\Screenshots\\testImage.png";
File des = new File (path);
FileHandler.copy(src, des);
System.out.println("Screen shot captured ");
driver.findElement(By.xpath("//button[@id='openwindow']")).click();
 Set<String> allWind = driver.getWindowHandles();
for (String child :allWind) {
	if(!parent.equalsIgnoreCase(child)) {
		driver.switchTo().window(child);
		System.out.println(driver.getTitle());
		
		
	}
}
/*
 * driver.switchTo().window(parent); WebElement
 * aD=driver.findElement(By.xpath("//input[@id='autocomplete']"));
 * aD.sendKeys("Ind");
 */
	}

}
