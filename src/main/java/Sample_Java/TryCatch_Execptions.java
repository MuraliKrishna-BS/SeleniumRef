package Sample_Java;

import org.testng.annotations.Test;

public class TryCatch_Execptions {
	int j=0;
//	@Test
	public void ExceptionError() {
		
		
		
		j=18/0; //direct execution giving ArithmeticException error
		
	}
	
	//@Test
	
	public void Error_Handle1_byErrorMessage() {
		
		try {
			
			j=10/0;
		}
		//Print Exception error message
		catch(ArithmeticException e) {
			
			System.out.println("Can't divide by zero"); 
		}
		catch(Exception e) {
			System.out.println("Something went wrong");
		}
	
	}
		
	//@Test
	public void Error_Handle2_byRetryLogic() {

		try {
			
			j=10/0;
		}
		//Print Exception error message
		catch(ArithmeticException e) {
			
			j=10/1;
			
			System.out.println("Can't divide by zero"); 
			System.out.println("Default value is j:"+j);
		}
		catch(Exception e) {
			System.out.println("Something went wrong");
		}
	}
	
	
		
	
	
}
