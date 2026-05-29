package seleniumPract;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownExample {

	public static void main(String[] args) throws IOException, InterruptedException {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
driver.manage().deleteAllCookies();
	driver.manage().window().maximize();
	WebElement dropdown= driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
	Select select = new Select (dropdown);
	select.selectByIndex(1);
	/*
	 * select.deselectByIndex(0); select.selectByValue("option2");
	 * select.deselectByValue("option2"); select.selectByVisibleText("option3");
	 */
List<WebElement> all = select.getOptions();

for (WebElement allO:all) {
	System.out.println(allO.getText());
}
}}
