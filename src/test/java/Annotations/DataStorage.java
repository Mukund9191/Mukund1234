package Annotations;

import org.testng.annotations.DataProvider;

public class DataStorage {
	
	@DataProvider (name= "FlipkartSearch")
	public String[] search() {
		
		String[] arr =new String[5];
		arr [0] = "mobile";
		arr [1] = "Laptop";
		arr [2] = "sunglasses";
		arr [3]	= "AC";
		arr [4] = "Bluetooth earbud";
		return arr;
		
	}

}
