package simple;

import org.testng.annotations.Test;

public class Test2 {
  
	
	@Test
    public void testB() {

        System.out.println("TestB - " + Thread.currentThread().getId());
    }
}
