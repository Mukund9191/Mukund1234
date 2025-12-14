package Annotations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionDemo {
	
	@Test
	public void flipkart() throws Exception {
	WebDriver w = new EdgeDriver();
	w.get("https://www.flipkart.com/");
	w.findElement(By.cssSelector("a[title=\"Cart\"]")).click();
	Thread.sleep(1000);
//	Hard Assertion --> prefer for only single assertion because after getting an assertion
	Assert.assertEquals(w.getTitle(), "Shopping cart | Flipkart.com");
	Assert.assertEquals(w.getCurrentUrl(), "https://www.flipkart.com/viewcart?marketplace=FLIPKART");
	
	
//	SoftAssert soft = new SoftAssert();
//	soft.assertEquals(w.getTitle(), "Shopping cart | Flipkart.co");
//	soft.assertEquals(w.getCurrentUrl(), "https://www.flipkart.com/viewcart?marketplace=FLIPKART");
//	soft.assertAll();
	
	
	
	}

}
