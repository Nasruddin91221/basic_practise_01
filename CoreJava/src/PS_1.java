
import org.testng.annotations.Test;

public class PS_1 extends PS {

	@Test
	public void testRun() {
		PS_2 ps2 = new PS_2(3); // Constructorf
		int a = 3;
		doThis();// Parent Class
		System.out.println(ps2.increment());
		System.out.println(ps2.decrement());
//		PS_3 ps3 = new PS_3(3);
		System.out.println(ps2.multiplyThree());
	}

}
 