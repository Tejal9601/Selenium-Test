package practicePackage;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pract1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		String parent = driver.getWindowHandle();
WebElement windo1= driver.findElement(By.xpath("//button[@id='openwindow']"));
windo1.click();
Set<String>allId= driver.getWindowHandles();
for (String child:allId) {
	if (!child.equalsIgnoreCase(parent)) {
		driver.switchTo().window(child);
		System.out.println(driver.getTitle());
	}
}
}
	public void p1() {
		
	}
}