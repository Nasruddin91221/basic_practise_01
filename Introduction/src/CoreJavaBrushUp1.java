
public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int myNum=5;
		String website="Nasruddin";
		char letter ='M';
		double dec = 12.6;
		boolean myCard=true;
//		System.out.println(myNum+" is the value stored in the myNum variable");
//		System.out.println(website+" is the value stored in the website variable");
//		System.out.println(letter+" is the value stored in the letter variable");
//		System.out.println(dec+" is the value stored in the dec variable");
//		System.out.println(myCard+" is the value stored in the myCard variable");
		
		//Arrays in Java 
		int [] arr = new int[5];
		arr[0]=1;
		arr[1]=2;
		arr[2]=3;
		arr[3]=4;
		arr[4]=5;
		
		int [] arr2= {7,8,9,10,11,12,13,14,15,16,17,18,19};
//		System.out.println("The value of arr2 variable  3rd index is "+arr2[3]);
		
		//forloop
		
		for (int i=0;i<arr.length;i++) {
//			System.out.println(arr[i]);
		}
		for (int i=0;i<arr2.length;i++) {
//			System.out.println(arr2[i]);
		}
		
		String[] names = {"Nasruddin","Naeem","Tanveer","Nisar"};
		
		for (int i=0;i<names.length;i++) {
			System.out.println(names[i]);
			
		}
		//Enhenced forloop
		for (String  s:names)
		{System.out.println(s);
		}
		
	}

}
