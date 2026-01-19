import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushup2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// In Arrays apply if conditions

		int arr[] = {3, 12, 20, 23, 24, 26, 28, 29, 30, 36, 39, 41, 44, 47, 48, 49, 50 };
		//check if array has multiple of 2 

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {

				//System.out.println(arr[i]);
				break;

			}
			else {
			//	System.out.println(arr[i]+" Is not multiple of 2 ");
			}
		}
		//Arraylist 
		ArrayList<String> a =new ArrayList<String>();
		
		a.add("Nasruddin");
		a.add("Naeem");
		a.add("Tanveer");
		a.add("Nisar");
		System.out.println(a.get(2));
		//create object of class - object.method
		
		for(int i=0;i<a.size();i++) {
			//System.out.println(a.get(i));
		}
		System.out.println("*************");
		//Enhenced forloop
		for(String val :a)
		{
			//System.out.println(val);	
		}
		//Items present in the boolean or not 
		System.out.println(a.contains("Tanveer"));
		
		String[] names = {"Nasruddin","Naeem","Tanveer","Nisar"};
		//Convert the Array to Array List
		List<String> nameArrayList=Arrays.asList(names);
		

	}

}
