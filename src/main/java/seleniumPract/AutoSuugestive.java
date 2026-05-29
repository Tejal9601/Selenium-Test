package seleniumPract;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AutoSuugestive {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		WebElement InputBox = driver.findElement(By.xpath("//input[@id='autocomplete']"));
		InputBox.sendKeys("Ind");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		List<WebElement> allOpt = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
				By.xpath("//ul[contains(@class,'ui-widget-content')]//li")));
		//List<WebElement> allOpt= driver.findElements(By.xpath("//ul[contains(@class,'ui-widget-content')]//li"));
		for (WebElement opt:allOpt) {
			if(opt.getText().equalsIgnoreCase("India")) {
				opt.click();
				File src =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				String path="C:\\Eclipse Workspace\\SeleniumProject\\Screenshots\\testImage.png";
				File des = new File (path);
				FileHandler.copy(src, des);
				System.out.println(InputBox.getAttribute("value"));
			//	driver.quit();
				
			}
			
		}
	}

}
