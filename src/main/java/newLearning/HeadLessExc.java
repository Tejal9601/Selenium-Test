package newLearning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadLessExc {
public static void main(String[] args) {
	


		System.setProperty("webdriver.chrome.driver", "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--headless");
		WebDriver driver = new ChromeDriver(option);
		driver.get("http://15.207.31.99/admin/assign-officer");
		System.out.println("Headless success");
	}

}
