package realPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DroDowns2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe ");

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		//Select DRopdwon
		
		  WebElement drop = driver.findElement(By.id("dropdown-class-example")); Select
		  select = new Select(drop); select.selectByIndex(1);
		  //select.selectByValue("Option2"); //select.selectByVisibleText("Option3");
		 
			Thread.sleep(1000);
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			
	WebElement serchBar= 		driver.findElement(By.id("autocomplete"));
	serchBar.sendKeys("AR");
	List<WebElement> allOpt= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@id='ui-id-1']//li")));
			String target ="Argentina";
			for (WebElement opt:allOpt) {
				if (opt.getText().contains(target)){
					opt.click();
					
				}
			}
			
	}


}
