package Sample_Java;

public class TryCatch_Throws {
	
	public static void Exception1() throws ArithmeticException {
		
		int j=0;
		
		j=20/0;
	}
	
	public static void main(String[] args) {
	
		try {
			Exception1();
		}
		catch(ArithmeticException e) {
			
			System.out.println("Not able to divide by zero");
		}
		
		
	}

}
