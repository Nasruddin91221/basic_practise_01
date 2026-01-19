
public class CoreJavaBrushup3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// String is an object which represent sequence of object

		String s = "Nasruddin Mohammad";
		String s1 = "Nasruddin Mohammad";

		// This is a String Literal because the new object create
		String s2 = new String("Welcome");
		String s3 = new String("Welcome");
		String s4 = "Naeem Mohiddin Mohammad";
		String[] splittedString = s4.split("Mohiddin");
		System.out.println(splittedString[0]);
		System.out.println(splittedString[1]);
		System.out.println(splittedString[1].trim());
		;
//		System.out.println(splittedString[2]);
//		for (int i = 0; i < s4.length(); i++) {
//			System.out.println(s.charAt(i));
//		}
		// for the Reverse string
		for (int i=s4.length()-1;i>=0;i--) {
			System.out.println(s4.charAt(i));
			
		}
		}
		
		
	}


