package Sample_Java;

import org.testng.annotations.Test;

public class TryCatch_CustomException_by_throw extends Exception {
	
	public TryCatch_CustomException_by_throw(String string)
	{
		super(string);
	}
	@Test
	public void Call_MyException() {
		
		int j=0;
		
		try {
			j= 18/30;
			
			if(j==0) {
				
				throw new TryCatch_CustomException_by_throw("Zero will be displayed-Default value");
			}
			
		}
		catch(TryCatch_CustomException_by_throw e){
			j=18/1;
			System.out.println("Print Default value");
			
		}
		
		System.out.println("Print J Value: "+j);
	}

}
