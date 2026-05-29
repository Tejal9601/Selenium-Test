package dropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class A1 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",  "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//1 Select 
		//2 custom
		//3 Multi select 
		//4 auto suggest 
		WebElement ele = driver.findElement(By.id(""));
		Select select = new Select (ele);
		select.selectByIndex(0);
		select.selectByValue("");
		select.selectByVisibleText("");
		
	WebElement drD= 	driver.findElement(By.id(""));
	drD.click();
	WebElement options= driver.findElement(By.xpath("//li[@text()='option2']"));
	options.click();
	
	WebElement drd2= driver.findElement(By.xpath(""));
	drd2.click();
WebElement opt1= driver.findElement(By.id(""));
opt1.click();
WebElement opt2= driver.findElement(By.id(""));
opt2.click();



WebElement searcBar = driver.findElement(By.id(""));
searcBar.sendKeys("");
List<WebElement> allOpt = driver.findElements(By.xpath(""));
String targ="";
for (WebElement opt : allOpt) {
	if (opt.getText().contains(targ)) {
		opt.click();
		
	}
	
}
	
	}

}
