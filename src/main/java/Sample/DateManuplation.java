package Sample;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateManuplation {
	public static void main(String[] args) {
		
		LocalDateTime TodayDate= LocalDateTime.now();
		System.out.println("Current Date is :  "+TodayDate);
		System.out.println("Current Date is :  "+LocalDateTime.now());
		
		DateTimeFormatter DateFmt=  DateTimeFormatter.ofPattern("dd-MMM-YYYY");
		System.out.println("Current Date in Required formate is :  "+DateFmt.format(TodayDate));
		System.out.println("Current Date in Required formate is :  "+DateTimeFormatter.ofPattern("dd-MMM-YYYY").format(TodayDate));
		
		System.err.println("For Current Date Adding 2 Days :"+TodayDate.plusDays(2));
		System.out.println("For Current Date Adding 2 Days in Required formate is :  "+DateFmt.format(TodayDate.plusDays(2)));
		
		System.err.println("For Current Date Substracting 2 Days :"+TodayDate.minusDays(2));
		System.out.println("For Current Date Substracting 2 Days in Required formate is :  "+DateFmt.format(TodayDate.minusDays(2)));

		String MyDate = DateFmt.format(TodayDate.minusDays(2));
		
		System.out.println("My Date in String is: "+MyDate);
		
		//Months
		System.err.println("For Current Date Adding 2 Months :"+DateFmt.format(TodayDate.plusMonths(2)));
		System.err.println("For Current Date Substracting 2 Months :"+DateFmt.format(TodayDate.minusMonths(2)));
		
		//Years
		System.err.println("For Current Date Adding 2 Years :"+DateFmt.format(TodayDate.plusYears(2)));
		System.err.println("For Current Date Substracting 2 Years :"+DateFmt.format(TodayDate.minusYears(2)));
		
	}

}
