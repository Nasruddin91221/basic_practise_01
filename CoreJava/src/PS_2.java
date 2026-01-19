
public class PS_2 extends PS_3 {
	int a;
	
 PS_2(int a) {
	    super(a);// Parent Class constructor is Invoked
		this.a = a;
		
	}

	// default constructor
	public int increment() {
		a = a + 1;
		return a;
	}

	public int decrement() {
		a = a - 1;
		return a;
	}

}
