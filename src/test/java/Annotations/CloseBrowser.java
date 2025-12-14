package Annotations;

import org.testng.annotations.AfterTest;

public class CloseBrowser extends BrowserLaunch {
	
	@AfterTest
	public void closeBrowser() {
		w.quit();
	}

}

