package simple;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class MultipleParameters {
	 @Test
	    @Parameters({"name", "college", "department"})
	    public void studentDetails(String name,
	                               String college,
	                               String dept) {

	        System.out.println("Name: " + name);
	        System.out.println("College: " + college);
	        System.out.println("Department: " + dept);
	    }
}
