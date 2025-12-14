package Annotations;

import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.BeforeMethod;

public class SearchMobiles extends NavigateToFlipkart {
 @BeforeMethod
 
 public void searchMobile () {
	 w.findElement(By.name("q")).sendKeys("Mobile", Keys.ENTER);
	 
 }
}
