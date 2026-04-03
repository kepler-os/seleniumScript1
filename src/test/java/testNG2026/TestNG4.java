package testNG2026;

import org.testng.annotations.Test;

public class TestNG4 {
	@Test  (dependsOnMethods = { "test2","test3"})
	public void test1(){
		System.out.println("hello test 1");
	}
	@Test 
	public void test2() {
		System.out.println("hello test 2"); 
	}
	@Test
	public void test3() {
		System.out.println("hello test 3");
	}


}
