package Sample;

public class Xpath_addingVariable_in_xpath {

	public static void main(String[] args) {


		String mstatus="single";
		String xpath="//input[@name='marital_status'][@id='"+mstatus+"']";
		

		System.out.println(xpath);

	}

}
