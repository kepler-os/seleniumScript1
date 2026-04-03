package testNG2026;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestNG3 {
@BeforeClass
	public void beforeclass() {
		System.out.println("this run one time before all tests");
	}
	@Test(priority=2)
	public void test1() {
		System.out.println("hello test 1");
	}
	@Test  (priority=1)
	public void test2() {
		System.out.println("hello test 2");
	}
	@AfterClass
	public void afterclass() {
		System.out.println("this will run one time after all tests ");
	}
}
