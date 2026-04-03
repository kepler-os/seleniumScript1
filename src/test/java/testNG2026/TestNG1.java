package testNG2026;

import org.testng.annotations.Test;

public class TestNG1 {
	
	
	@Test(invocationCount=3)
	public void test1(){
		System.out.println("Hello");
	}
	
	public void test2() {
		System.out.println("Method without @Test"); //this will not run bcoz no @Test
	}

}
