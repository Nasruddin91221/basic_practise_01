
public class methodsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		methodsDemo d =new methodsDemo();
		String names=d.getData();
		System.out.println(names);
		methodsDemo2 d1 = new methodsDemo2();
		String s1=d1.userGetData();
		System.out.println(s1);
		getData2();
		
	}
	public String getData() 
	{ 
		System.out.println("Hello World");
		return "I'm Nasruddin Mohammad";
		
		}
	public static String getData2() 
	{ 
		System.out.println("Hello World 2");
		return "I'm Nasruddin Mohammad 2";
		
		}


}
