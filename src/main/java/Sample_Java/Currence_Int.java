package Sample_Java;

public class Currence_Int {

	public static void main(String[] args) {

		String A =" Rs. 1,23,500";
		//Remove unwanted characters
		
		 A= A.replace("Rs.", "");
		System.out.println("Remove Rs.:    "+A);
		 A= A.replace(",", "");
		 System.out.println("Remove Comma :    "+A);
		 
		 int A1= Integer.parseInt(A.trim());
		 
		 System.out.println("String to Int: "+A1);
		

	}

}
