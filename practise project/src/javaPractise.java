
public class javaPractise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 9, b = 5, c = 5;

		// Arthematic operators
//		System.out.println(a + b);// 14
//		System.out.println(a - b);// 4
//		System.out.println(a * b);// 45
//		System.out.println(a / b);// 1
//		System.out.println(a % b);// 4
//		System.out.println(++a);// 10
//		System.out.println(--a);// 4

		// Relations operators

//		System.out.println(a == b);// False
//		System.out.println(a != b);// True
//		System.out.println(b > a);// False
//		System.out.println(a < b);// False
//		System.out.println(b < a);// True
//		System.out.println(a <= b);// False
//		System.out.println(b <= a);// True
//		System.out.println(b <= c);// True

		// Logical operators
//		System.out.println();
		boolean d = true, e = false, f = false, g = true;

//		System.out.println(d && e);
//		System.out.println(d && g);
//		System.out.println(d || e);
//		System.out.println(d || g);
//		System.out.println(!e);
//		System.out.println(!g);

		// Assignment operators
		int h = 8, i = 7, j = 2;
//		System.out.println();

		int k = 7, l = 2;

		boolean m = (k > l) ? true : false;
//		System.out.println(m);

//		System.out.println("The Sum of K= " + k + " and L =" + l + " is " + k + l);

		// Switch Case
		int n = 7;
		switch (n) {
		case 0:
//			System.out.println("Inside case 0");
//			System.out.println("Inside case 0");
//			System.out.println("Inside case 0");
			break;
		case 1:
//			System.out.println("Inside case 1");
//			System.out.println("Inside case 1");
//			System.out.println("Inside case 1");
			break;
		case 2:
//			System.out.println("Inside case 2");
//			System.out.println("Inside case 2");
//			System.out.println("Inside case 2");
			break;
		default:
//			System.out.println("Inside default ... as no case is matching");
//			System.out.println("Inside default ... as no case is matching");
//			System.out.println("Inside default ... as no case is matching");
			break;

		}
//		System.out.println("After Switch case ");

		// While and Do Wile Loop

		int o = 9, p = 6;
		int q = 0;
//		

//		while(o<p) {
//			System.out.println("Inside while loop ");		
//		}
		do {
//			System.out.println("Inside do while loop ");
			q++;

		} while (q < 5);

		// For Loop

		for (int r = 0; r < 5; r++) {
//			System.out.println("Inside for loop ");

		}

		int s = 0;
		while (s <= 7) {
			if (s == 3) {
				s++;

				continue;
			}
//			System.out.println("Inside While loop having an s value of " + s);
			s++;
		}

		// int t[]=new int[5];// 1-D Array

//		t[0]=9;
//		t[1]=10;
//		t[2]=22;
		int[] t = { 7, 8, 9, 6, 5, 4, 3, 1, 2 };// 1-D Array (shot cut form)
//		System.out.println("The Size of the array is "+ t.length);//3
//		System.out.println(t[0]);
//		System.out.println(t[1]);
//		System.out.println(t[2]);
//		for (int u=0;u<t.length;u++) {
//		System.out.println(t[u]);
//		};
		for (int u : t) {

			if (u == 5)
				break;
//			System.out.println(u);
		}

//		int v[][]=new int[3][4];// 2-D Array

//		v[0][0]=8;
//		v[0][1]=9;
//		v[0][2]=7;
//		
//		v[1][0]=6;
//		v[1][1]=5;
//		v[1][2]=4;
//		v[1][3]=3;
		int [][] v= {{ 8, 9, 7,8 }, { 6, 5, 4,8 }};// 2-D Array (shot cut form)
		for (int row = 0; row < v.length; row++) {

			for (int col = 0; col < v[0].length; col++) {
				System.out.println(v[row][col]);
			}

		
//			System.out.println(v[0].length);
//			System.out.println(v[1].length);

		}

//		System.out.println(v[0][0]);
//		System.out.println(v[0][1]);
//		System.out.println(v[0][2]);
//		System.out.println(v[1][0]);
//		System.out.println(v[1][1]);
//		System.out.println(v[1][2]);
//		System.out.println(v[1][3]);

	}

}