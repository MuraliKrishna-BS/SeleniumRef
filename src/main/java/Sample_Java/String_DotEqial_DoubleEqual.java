package Sample_Java;

public class String_DotEqial_DoubleEqual {

	public static void main(String[] args) {
		String S1="Murali";
		String S2="Murali";
		String S3= new String("Murali");
		String S4= "Krishna";
		String S5= new String("Murali");
		System.out.println("Comparing S1 & S2 Strings with.equls "+S1.equals(S2));
		System.out.println("Comparing S1 & S2 Strings with ==  "+(S1==S2));
		System.out.println("Comparing S1 & S2 Strings with !=  "+(S1!=S2));
		
		System.out.println("Comparing with Different Ref .equal "+(S2.equals(S3))); //True
		System.out.println("Comparing with Different Ref '=='  "+(S2==S3)); //False
		// Different Ref. same value can't compare with '==' want to use .equal

	}

}
