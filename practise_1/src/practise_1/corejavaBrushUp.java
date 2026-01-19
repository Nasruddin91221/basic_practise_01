package practise_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class corejavaBrushUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
// Dtata Types 
		
		int myNum = 5;															// Number
		String website = "www.google.com";										// String
		char letter = 'N';														// Character
		double dec = 9.1223323;													// Decimal
		boolean myCard = true;													// Boolean	
//		System.out.println(website + " This is the Website of GOOGLE" );		// Print the output in console
// Array -1
		int[] arr =new int [10] ;
		arr[0]=23;
		arr[1]=25;
		arr[2]=35;
		arr[3]=43;
		arr[4]=34;
		//Array -2
		int[] arr2 = {86,65,76,44,54,35,66,75,53};
//		System.out.println(arr2[4]);
		
//Forloop
		
		for (int i = 0 ; i<arr.length ; i++) {
//			System.out.println(arr[i]);
		}
//Array of String - 1;
		
		String[] name = {"Nasruddin","Naeem","Nisar","Tanveer"};    // Now this Code is comment because same is implimented below in the line no.77
		
		for (int j = 0 ; j<name.length ; j++) 
{
//			System.out.println(name[j]);
}
//Enhanced ForLoop
		for( String s: name) {
//			System.out.println(s);
		}
//Print the values by using Array which are multiple by 2 
		int [] arr3 = {2,4,5,6,7,8,8456,45,6,546,45,6,456,45,4,656,546,465,465};
		for(int k=0; k<arr3.length;k++) {
			if(arr3[k]%2==0) {
//				System.out.println(arr3[k]+" Is * by 2");
//				break;           															// If the condition satisfy appay Break 
			}else {
//				System.out.println(arr[3] +" Is not multiple of 2" );
			}
			
		}
		//Array List
		ArrayList<String> a= new ArrayList<String>();					// Create object of the class - objec.method 
		a.add("Fazil");
		a.add("Shakeel");
		a.add("Sabir");
		a.add("Zakir");
//		System.out.println(a.get(0));
		// For Loop to iterate over the arrayList
		for(int l=0;l<a.size();l++) {
			System.out.println(a.get(l));
		}
		System.out.println("********************");
//		// Enhanced forloop
		for(String val:a) {
			System.out.println(val);
		}
		// Item Present in the ArrayList or Not 
		System.out.println(a.contains("Sabir"));
//		Checking the Normal array after convert as ArrayList  
		String[] name1 = {"Nasruddin","Naeem","Nisar","Tanveer"};
		List <String> nameArraysList =Arrays.asList(name1);
		System.out.println(nameArraysList.contains("Nasruddin"));;
	}
	

}
