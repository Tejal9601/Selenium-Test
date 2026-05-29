package seleniumPract;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Pract7 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
WebElement inputBox = driver.findElement(By.xpath("//input[@id='autocomplete']"));
inputBox.sendKeys("Ken ");

//List<WebElement > allOpt = driver.findElements(By.xpath("//ul[@id='ui-id-1']//li"));
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
List<WebElement> allOpt = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//ul[@id='ui-id-1']//li")));
for (WebElement opt :allOpt) {
	if (opt.getText().equalsIgnoreCase("Kenya")){
			opt.click();
}
	}

}}
