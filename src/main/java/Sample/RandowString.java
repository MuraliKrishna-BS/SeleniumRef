package Sample;

import org.apache.commons.lang3.RandomStringUtils;

public class RandowString {

	public static void main(String[] args) {

		String randow= RandomStringUtils.random(15, "ABCDEFGHIJKLMNOP123456");
		
		System.out.println(randow);

	}

}
