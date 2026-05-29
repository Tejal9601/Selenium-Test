package seleniumPract;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Window2 {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	String parent = driver.getWindowHandle();
	
	driver.findElement(By.id("openwindow")).click();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	Set<String> allWind= driver.getWindowHandles();
	for (String child:allWind) {
		if(!parent.equalsIgnoreCase(child)) {
			driver.switchTo().window(child);
		String 	ti= driver.getTitle();
		System.out.println(ti);
		
		}
	}
	}

}
