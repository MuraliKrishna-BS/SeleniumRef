package Sample;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;

public class CurrrentDate {

	public static void main(String[] args) {
		
		Date d1 = new Date();
		int d=d1.getDate();
		long t= d1.getTime();
		int d2=Calendar.getInstance().get(Calendar.MONTH)+1; 
		 SimpleDateFormat M = new SimpleDateFormat("MMM"); 
		 String strMonth= M. format(new Date()); 
		 SimpleDateFormat Y = new SimpleDateFormat("YYYY");
		 String Year= Y. format(new Date()); 
	
		System.out.println("Current Full Date: "+d1 );
		System.out.println(" \n Current Date: " +d);
		System.out.println(" \n Current Month: "+strMonth);
		System.out.println(" \n Current Year: "+Year);
		System.out.println("\n Current Time in Digits: "+t);
		System.out.println("\n Current Month in Digits: "+d2);
		
		LocalDate ld = LocalDate.now();
		String Today= ld.toString();
		System.out.println("Today Date is:"+Today);
		
		
		
		
		

	}

}
