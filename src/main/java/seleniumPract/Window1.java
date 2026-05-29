package seleniumPract;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class Window1 {

	public static void main(String[] args) {


		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		String parent = driver.getWindowHandle();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//button[@id='openwindow']")).click();
	Set<String> allWind = driver.getWindowHandles();
		
	int count = 	allWind.size();
	System.out.println(count);
	for(String child :allWind) {
		if (!child.equalsIgnoreCase(parent)) {
			driver.switchTo().window(child);
		String titleOfPage = driver.getTitle();
		
		System.out.println(titleOfPage);
		}
	}
}}
