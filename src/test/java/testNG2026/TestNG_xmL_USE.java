package testNG2026;

import org.testng.annotations.Test;

public class TestNG_xmL_USE {    

	@Test (groups="suresh")
	public void test1(){
		System.out.println("hello test 1");
	}
	@Test (groups="suresh")
	public void test2() {
		System.out.println("hello test 2"); 
	}
	@Test(groups="mukesh")
	public void test3() {
		System.out.println("hello test 3"); /*TESTNG.XML USED to run multiple classes,specific methods,groups etc at once.*/
	}


}

