package Annotations;

import java.util.Set;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCondition2  extends SearchMobiles{

	@Test
	public void product() throws Exception {
		w.findElement(By.className("CGtC98")).click();
		String main = w.getWindowHandle();
		Set<String> multi = w.getWindowHandles();
		for (String m : multi) {
			if (!main.equals(m)){
			w.switchTo().window(m);
			Thread.sleep(1000);
			String buynowText = w.findElement(By.cssSelector("button[class=\"QqFHMw vslbG+ _3Yl67G _7Pd1Fp\"]")).getText();
			Assert.assertEquals(buynowText, "BUY NOW");
			
			}
		}
		
	}
}
