package Sample;

public class forloop_vs_EnacedForloop {

	public static void main(String[] args) {
		
		String[] Name = {"Raja", "Rani", "Mantri"};
		
		for (int i=0; i<Name.length; i++) {
			
			System.out.println(Name[i]);
		}

		for (String N: Name) {
			System.out.println(N);
		}
	}

}
