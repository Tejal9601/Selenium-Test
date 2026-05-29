package realPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDown1 {

	public static void main(String[] args) {
		//ul//li[@class='ui-menu-item']
		System.setProperty("webdriver.chrome.driver",  "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement serachBar = driver.findElement(By.id("autocomplete"));
		serachBar.sendKeys("Ind");
		List<WebElement>allOpt = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul//li[@class='ui-menu-item']"))) ;
		String target ="India";
		for (WebElement opt :allOpt) {
			if (opt.getText().contains(target)) {
				opt.click();
				System.out.println(opt.getText());
			}
		}
	}

}
