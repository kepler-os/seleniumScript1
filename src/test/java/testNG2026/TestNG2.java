package testNG2026;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class TestNG2 {
	
	@BeforeMethod
	public void beforemethod() {
		System.out.println("Hello before method");
	}
	@Test
	public void test1() {
		System.out.println("Hello test 1");
	}
	@Test
	public void test2() {
		System.out.println("Hello test 2");
	}
	@AfterMethod
	public void aftermethod() {
		System.out.println("Hello after method");
	}

}
