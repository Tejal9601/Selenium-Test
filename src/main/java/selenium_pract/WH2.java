package selenium_pract;
import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
public class WH2 {

	public static void main(String[] args) throws IOException {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
String path="C:\\Users\\TEJAL.SHINDE\\Pictures\\New folder\\screenshot_1.png";
File des = new File(path);
FileHandler.copy(src, des);
System.out.println("Screenshot Captured");

String parent = driver.getWindowHandle();
WebElement ele= driver.findElement(By.id("openwindow"));
ele.click();
Set<String> allWindows = driver.getWindowHandles();
for (String child :allWindows) {
	if (!parent.equalsIgnoreCase(child)) {
		driver.switchTo().window(child);
		System.out.println(driver.getTitle());
	}
}
	}

}
