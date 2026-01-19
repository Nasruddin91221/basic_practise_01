package practise_1;

public class corejavaBrushUp_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// String is an object // String literal
//		String s = "Nasruddin Mohammad Academy";
		String s1 = "Nasruddin Mohammad Academy";
		// new
		String s2 = new String("Welcome");
		String s3 = new String("Welcome");

		String s = "Nasruddin Mohammad Academy";
		String[] splittedString = s.split("Mohammad");
		System.out.println(splittedString[0].trim());
		System.out.println(splittedString[1].trim());
//		for (int i=0;i<s.length();i++) {
//			System.out.println(s.charAt(i));
//		}

		// TASK
		// Print the String in Reverse
		String company = "Hardwin Software solution";
		for (int j = company.length() - 1; j >= 0; j--) {
			System.out.println(company.charAt(j));

			

		}

	}

}
