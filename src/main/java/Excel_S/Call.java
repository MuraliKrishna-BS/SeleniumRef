package Excel_S;

import java.io.IOException;
import java.util.ArrayList;

import Excel_Method.ExcelDataCall_Method.*;

public class Call {

	public static void main(String[] args) throws IOException  {
		
		
		String Path ="D:\\PER\\QA Study Documents\\Excel data sheet.xlsx";
		
		ArrayList XD=ExcelData1.ExcelData(Path, "TestData1", "PlaceID", null, 1985);

		//String ExcelPathValue, String SheetName, String TestCaseHeader, String TestCaseName, int TestCaseNumericName
		
		XD.get(1);
		
		System.out.println("Test");
	
		
	}

}
