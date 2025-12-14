package Annotations;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Testcondition1 extends NavigateToFlipkart {
	@Test
	public void CartButton() throws Exception {
		w.findElement(By.cssSelector("a[title=\"Cart\"]")).click();
		Thread.sleep(1000);
		Assert.assertEquals(w.getTitle(), "Shopping Cart | Flipkart.com");
	}
	

}
