package Annotations;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class BrowserLaunch {

	
	static WebDriver w;
	@Parameters
	@BeforeTest
	public void launchanBrowser(String value) {
		
		if (value.equals("chrome")) {
			w = new ChromeDriver();
		} else if ( value.equals("Edge")) {
			w = new EdgeDriver();
		} else {
			w = null;
		}

		w.manage().window().maximize();
		
	}
	
}
