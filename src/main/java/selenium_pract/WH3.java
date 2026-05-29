package selenium_pract;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class WH3 {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver","C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
String parent =driver.getWindowHandle();
WebElement ele= driver.findElement(By.id("openwindow"));
ele.click();
Set<String> allWindows= driver.getWindowHandles();
for (String child :allWindows) {
	if(!parent.equalsIgnoreCase(child)) {
		driver.switchTo().window(child);
		System.out.println(driver.getTitle());
	}
}
	}
	public void a1() {
		WebElement elem = driver.findElement(By.id("countery"));
		Select select = new Select (elem);select.selectByIndex(1);
		
	}
	@DataProvider (name="data");
	public object[][]getData(){
		return new Object[] {{"s=user1","pass1"},{"user2","pass2"}};
	}
	
@Test 
public void loginTest (String un , String pass) {
	ele.sendKeys(un);
}
}
