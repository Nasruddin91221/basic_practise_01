import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class PS {

	public void doThis() {
		System.out.println("I'm Here");
	}
	@BeforeTest
	public void beforeRun() {
		System.out.println("Run Me Before");
	}
	@AfterTest
	public void afterRun() {
		System.out.println("Run Me After");
	}
}
