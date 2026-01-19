package practise_1;

public class methodsDemo_01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// OWN CLASS 
		methodsDemo_01 d = new methodsDemo_01();
		String name = d.getData();
		System.out.println(name);
		// Another CLASS methodsDemo_02
		methodsDemo_02 d2 = new methodsDemo_02();
		String work=d2.getUserData();
		System.out.println(work);
		// OWN METHOD (STATIC) without object we are calling Directly 
		getData2();
		

	}
	public String getData() {
	System.out.println("Welcome To Nasruddin World");
	return "I'am Nasruddin Mohammad";
	}
	public static String getData2() {
		System.out.println("Which is located in India");
		return "I'am Nasruddin Mohammad";
		}

}
