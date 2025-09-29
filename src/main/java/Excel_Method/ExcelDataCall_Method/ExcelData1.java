package Excel_Method.ExcelDataCall_Method;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelData1 {
	
	public static ArrayList<String> ExcelData(String ExcelPathValue, String SheetName, String TestCaseHeader, String TestCaseName, int TestCaseNumericName) throws IOException
	{
		String ExcelPath= ExcelPathValue;//"D:\\PER\\QA Study Documents\\Excel data sheet.xlsx"; // Note
			
			FileInputStream ExcelData= new FileInputStream(ExcelPath);  // Note
			
			XSSFWorkbook Workbook = new XSSFWorkbook(ExcelData);  // Note
			
			ArrayList<String> arr= new ArrayList<String>();  
			
			for (int i=0; i< Workbook.getNumberOfSheets(); i++) // Note
			{
				if (Workbook.getSheetName(i).equalsIgnoreCase(SheetName)) // Note
				{
					XSSFSheet Sheet = Workbook.getSheetAt(i); // Note
					
				Iterator<Row>	Rows = Sheet.iterator();  // Note
				
				Row FirstRow = Rows.next(); // Note
				
				Iterator<Cell>	Cell1 = FirstRow.cellIterator(); // Note
				int Column = 0;
				for (int k=0; Cell1.hasNext(); k++)
				{
					Cell FirstCol = Cell1.next();
					
					if(FirstCol.getStringCellValue().equalsIgnoreCase(TestCaseHeader))
					{
						Column=k;
					}
				}
										
				for (int j=0; Rows.hasNext(); j++)
				{
					Row CurrentRow = Rows.next();
					if (CurrentRow.getCell(Column).getCellType()==CellType.STRING)
						
					{
					
				if(	CurrentRow.getCell(Column).getStringCellValue().equalsIgnoreCase(TestCaseName))
					
				{
					Iterator<Cell>	CurrentCell	=CurrentRow.cellIterator();
					
					for (int l=0; CurrentCell.hasNext(); l++)
					{				
						Cell cell = CurrentCell.next();  
						switch (cell.getCellType())               
						{  
						case STRING:    //field that represents string cell type  
					//	System.out.println(cell.getStringCellValue()); 
						arr.add(cell.getStringCellValue());
						break;  
						case NUMERIC:    //field that represents number cell type  
						//System.out.println(cell.getNumericCellValue());  
						arr.add(NumberToTextConverter.toText(cell.getNumericCellValue())); // CONVERSTS THE ARRAY ELEMETN FROM NUMERIC TO STRING
						break;  
						default: System.out.println("Not defined the Formate: "+cell.getCellType());
						}  
					}
								}
					} else
					{
						if(	CurrentRow.getCell(Column).getNumericCellValue()==TestCaseNumericName)
							
						{
							Iterator<Cell>	CurrentCell	=CurrentRow.cellIterator();
							
							for (int l=0; CurrentCell.hasNext(); l++)
							{				
								Cell cell = CurrentCell.next();  
								switch (cell.getCellType())               
								{  
								case STRING:    //field that represents string cell type  
							//	System.out.println(cell.getStringCellValue()); 
								arr.add(cell.getStringCellValue());
								break;  
								case NUMERIC:    //field that represents number cell type  
								//System.out.println(cell.getNumericCellValue());  
								arr.add(NumberToTextConverter.toText(cell.getNumericCellValue())); // CONVERSTS THE ARRAY ELEMETN FROM NUMERIC TO STRING
								break;  
								default: System.out.println("Not defined the Formate: "+cell.getCellType());
								}  
							}
						
						}
										}
					}
									}}
			return arr;
		
		}

}
