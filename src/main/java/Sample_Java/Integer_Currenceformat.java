package Sample_Java;

public class Integer_Currenceformat {

	public static void main(String[] args) {

		
		int A2 =2123500;
		//Adding comma between the string
		java.text.DecimalFormat formate = new java.text.DecimalFormat("Rs'.' #,###");
		String A21= formate.format(A2);
		System.out.println("from:  "+A2+"--->"+A21);
		
		
	}

}
