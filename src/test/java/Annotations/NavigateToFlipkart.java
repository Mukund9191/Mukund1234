package Annotations;

import org.testng.annotations.BeforeClass;

public class NavigateToFlipkart extends CloseBrowser {
	
	@BeforeClass
	public void NavigateToFlipkartSite() {
		w.get("https://www.flipkart.com/");
	}
	

}
