package Sample;

public class String_Operations {

	public static void main(String[] args) {
		
		
		String S1 = "My Name is BS Muralikrishna";
		
		
		
		System.out.println(S1.split("is"));
		
		for(int i=0; i<S1.split("is").length; i++) {
			
			System.out.println(S1.split("is")[i]);
		}
		
		String S2= (S1.split("is")[1]+ S1.split("is")[2]).trim(); // joining 2 strings
		String S3= (S1.split("is")[1].concat(S1.split("is")[2])).trim();// joing 2 strings
		System.out.println("By using + Operator: "+S2);
		System.out.println("By using Concat Operator: "+S3);
		
		System.out.println(S2.length());
		///////////////1st way for reverse
		String Rev1="";
		for(int j=S2.length()-1; j>=0; j--) {
			
			Rev1=Rev1+S2.charAt(j);
			
		}
		
		System.out.println("Answer1: "+Rev1);
		
		////////////////2nd way for reverse
		
		StringBuffer sb= new StringBuffer(S2);
		System.out.println("Answer2: "+sb.reverse());
		
		
	}

}
