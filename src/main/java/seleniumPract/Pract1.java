package seleniumPract;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pract1 {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
 	driver.get("https://espapp.mygetepay.com/#/login");
 	driver.manage().window().maximize();
	
	
	
	}

}
