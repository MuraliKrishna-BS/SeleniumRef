
public class stringequal {

	public static void main(String[] args) {

		String s1="Murali";
		String s2="Murali";
		String s3= new String("Murali");
		String s4= new String("Murali");
		
		System.out.println(s1==s2);
		System.out.println(s1.equals(s2));

		System.out.println(s1==s3);
		System.out.println(s1.equals(s3));
		
		System.out.println(s3==s4);
	}

}
