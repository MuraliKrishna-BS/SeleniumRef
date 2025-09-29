package Sample;

import java.util.Scanner;

public class UserInput_Console {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the Name to Display");
		String Name=
				sc.nextLine();
		
		System.out.println("Given Name is: "+Name);

	}

}
