package Utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import ConstantsData.ConstantData;

public class FetchDatafromExcel {
	
	public static String getLoginDetails(int x, int y) throws IOException
	{
		
		FileInputStream fs = new FileInputStream(ConstantData.EXCEL_DATA);
		XSSFWorkbook wb = new XSSFWorkbook(fs);
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFCell  value = sheet.getRow(x).getCell(y);
		String Loginvalues = value.toString();
		return Loginvalues;
		
		
		
		
	}
	
	
	

}
