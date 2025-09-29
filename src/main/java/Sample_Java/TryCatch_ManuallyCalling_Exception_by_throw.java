package Sample_Java;

import org.testng.annotations.Test;

public class TryCatch_ManuallyCalling_Exception_by_throw {

	int j=0;
	
	@Test
	public void ManallyCallingException() {
		
	try {
			
			j=10/20; //value is zero - 
			
			if(j==0) {
				
				throw new ArithmeticException("I don't want to show Zero"); //with the help of throw keyword, we can call exception
			}
		}
		
		catch(ArithmeticException e) {
			
			j=10/1;
			
			//System.out.println("Can't divide by zero"); 
			System.out.println("Default value is j:"+e);
		}
		catch(Exception e) {
			System.out.println("Something went wrong");
		}
	
	System.out.println("Value of J:" +j);
		
	}
	
}
