package newLearning;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownloadAndUpload {

	public static void main(String[] args) {
		String downloadPath="";
				
Map <String , Object> prefs = new HashMap<>();
prefs.put("download.default_directory", downloadPath);
prefs.put("download.prompt_for_download", prefs);

ChromeOptions options = new ChromeOptions();
options.setExperimentalOption("prefs", prefs);
//WebDriver driver = new ChromeDriver(options);
	}

}
