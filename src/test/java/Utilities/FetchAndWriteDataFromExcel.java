package Utilities;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import ConstantData.ConstantsDataPath;
public class FetchAndWriteDataFromExcel {
	public static String getValueExcel(int x,int y) throws IOException
	{
		FileInputStream fs=new FileInputStream(ConstantsDataPath.WriteFilePath);
		XSSFWorkbook wb=new XSSFWorkbook(fs);
		XSSFSheet sheet=wb.getSheetAt(0);
		XSSFCell cellvalue= sheet.getRow(x).getCell(y);
		String value=cellvalue.toString();
		System.out.println("Cell Value is==>"+value);
		return value;
	}


	public static void setValueExcel(int rowid,int colid,String data) throws IOException
	{
		System.out.println("Inside setValueExcel");
		FileInputStream fis=new FileInputStream(ConstantsDataPath.WriteFilePath);
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sheet=wb.getSheetAt(0);
		XSSFRow row=sheet.getRow(rowid);
		if(row==null)
		{
			row=sheet.createRow(rowid);
		}
		
		
		XSSFCell cell=row.getCell(colid);
		if(cell==null)
		{
			cell=row.createCell(colid);
		}
		cell.setCellValue(data);
		fis.close();
		FileOutputStream fos=new FileOutputStream(ConstantsDataPath.WriteFilePath);
		wb.write(fos);
		fos.close();
		wb.close();
	}
	
	public static void writeCustomerDataToExcel(Map<String, String> customerData) throws IOException {
	    
	    // Define the fixed order of columns to ensure consistent layout
	    List<String> columnOrder = Arrays.asList(
	        "CustomerID", "CustName", "Gender", "Birthdate",
	        "Address", "City", "Pin", "MobileNo", "Email"
	    );

	    // Define the Excel file location using a constant path
	    File file = new File(ConstantsDataPath.WriteFilePath);
	    
	    // Declare workbook and sheet
	    XSSFWorkbook workbook;
	    XSSFSheet sheet;

	    // Check if the file already exists
	    if (file.exists()) {
	        // Open the existing workbook and get the first sheet
	        FileInputStream fis = new FileInputStream(file);
	        workbook = new XSSFWorkbook(fis);
	        sheet = workbook.getSheetAt(0);
	        fis.close();
	    } else {
	        // Create a new workbook and sheet if file doesn't exist
	        workbook = new XSSFWorkbook();
	        sheet = workbook.createSheet("Customer Data");

	        // Create the header row (only once) with defined column order
	        Row headerRow = sheet.createRow(0);
	        for (int i = 0; i < columnOrder.size(); i++) {
	            headerRow.createCell(i).setCellValue(columnOrder.get(i));
	        }
	    }

	    // Determine the next empty row in the sheet
	    int nextRowIndex = sheet.getLastRowNum() + 1;

	    // Create a new row to write the customer data
	    Row dataRow = sheet.createRow(nextRowIndex);

	    // Write each field in the predefined column order
	    for (int i = 0; i < columnOrder.size(); i++) {
	        String key = columnOrder.get(i); // Field name
	        String value = customerData.getOrDefault(key, ""); // Use empty string if value is missing
	        dataRow.createCell(i).setCellValue(value);
	    }

	    // Write the updated workbook back to the file system
	    FileOutputStream fileOut = new FileOutputStream(file);
	    workbook.write(fileOut);

	    // Always close resources to prevent memory leaks
	    workbook.close();
	    fileOut.close();
	}

}

