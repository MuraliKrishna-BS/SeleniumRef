package Sample;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Assertions_TestNG {
	
	@Test
	public void HardAssertions() {
		
		String S1="Murali";
		String S2="Murali";
		String S3= new String("Murali");
		String S4= "Krishna";
		String S5= new String("Murali");

		
		System.out.println("Assertions:");
		
		System.out.println("Comparing S1 & S2 Strings with.equls "+S1.equals(S2));
		System.out.println("Comparing S1 & S2 Strings with ==  "+(S1==S2));
		System.out.println("Comparing S1 & S2 Strings with !=  "+(S1!=S2));
		
		System.out.println("Comparing with Different Ref "+(S2.equals(S3))); //True
		System.out.println("Comparing with Different Ref "+(S2==S3)); //False
		// Different Ref. same value can't compare with '==' want to use .equal
		
		//###### assertEqual can compair with both same Ref.& Different Ref.
		Assert.assertEquals(S1, S2); // same Ref. strings
		Assert.assertEquals(S1, S3); // Different Ref. Strings
		Assert.assertEquals(S3, S5); // Different Ref. Strings
		
		//###### assertTrue can compair with only same Ref.
		Assert.assertTrue(S1==S2); // same Ref. strings
		// Assert.assertTrue(S1==S3); // Will not work for Different Ref. Strings
		
		//###### assertFalse same as assertTrue can compair with only same Ref.
		Assert.assertFalse(S1==S4); // same Ref. strings
		//Assert.assertFalse(S1!=S3); // Will not work for Different Ref. Strings
		
		//###### assertSame same as assertTrue & assertFalse can compair with only same Ref.
		Assert.assertSame(S1, S2); // Ref. to same object
		//Assert.assertSame(S2, S3); // Will not work for Different Ref. Strings
		
		String N=null;
		String M="Not Null";
		
		Assert.assertNull(N);
		Assert.assertNotNull(M);
		
		

		
	}

}
