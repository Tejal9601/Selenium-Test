package seleniumPract;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Pract6 {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String path="C:\\Users\\TEJAL.SHINDE\\Pictures\\New folder.png";
		File des = new File(path);
		FileHandler.copy(src, des);
System.out.println("Screen shot captured");
		String parent = driver.getWindowHandle();
		driver.findElement(By.xpath("//button[@id='openwindow']")).click();
	Set<String> allwind= driver.getWindowHandles();
	for (String child:allwind) {
		if(!parent.equalsIgnoreCase(child)) {
			driver.switchTo().window(child);
			System.out.println(driver.getTitle());
			
		}
	}
	}

}
