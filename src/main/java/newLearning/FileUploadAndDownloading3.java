package newLearning;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileUploadAndDownloading3 {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",  "C:\\Users\\TEJAL.SHINDE\\ChromeDrivers\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
	
	String downloadPath= System.getProperty("user.dir")+"\\downloads";
	
	Map<String, Object> prefs = new HashMap<>();
	prefs.put("download.default_directory", downloadPath);
	prefs.put("download.prompt_for_download", false);
	 
	ChromeOptions options = new ChromeOptions();
	options.setExperimentalOption("prefs", prefs);
	WebDriver driver = new ChromeDriver(options);
	driver.get("");
		
	}

}
