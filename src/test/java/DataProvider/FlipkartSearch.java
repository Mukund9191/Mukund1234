package DataProvider;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.annotations.Test;
public class FlipkartSearch {
	WebDriver w;
	@BeforeMethod
	public void launchBrowser() {
		w = new ChromeDriver();
		w.get("https://www.flipkart.com/");
	}
	@Test (dataproviderClass = DataStorage.class,dataProvider = "FlipkartSearch");
	

}
