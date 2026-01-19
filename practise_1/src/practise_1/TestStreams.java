package practise_1;

import java.util.ArrayList;

import org.testng.annotations.Test;

public class TestStreams {
//	Count the number of Starting with Alphabets in a list 
	
	ArrayList<String> names = new ArrayList<String>();
	@Test
	public void regular() {
		names.add("Mahesh");
		names.add("Kadhir");
		names.add("Jasmine");
		names.add("Vinodh");
		names.add("Aanandh");
		int count = 0;
		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i);
			if (actual.startsWith("A")) {
				count++;
			}
		}
		System.out.println(count);
	}
	
	
	
}
