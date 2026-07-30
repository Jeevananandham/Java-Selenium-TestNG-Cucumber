package simple;

import org.testng.annotations.Test;

public class Test1 {
	 @Test
	    public void testA() {

	        System.out.println("TestA - " + Thread.currentThread().getId());
	    }
	 
}
