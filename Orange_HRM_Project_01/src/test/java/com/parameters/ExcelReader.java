package com.parameters;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader{
	public Map<String,String> getRowData(String filePath, String sheetName, int rowNumber){
		//Create the map to return
		Map<String,String> dataMap = new HashMap<>();
		DataFormatter formatter = new DataFormatter();

		// Create a try-with-resource-catch-block
		try(FileInputStream fis = new FileInputStream(filePath);
				XSSFWorkbook workbook = new XSSFWorkbook(fis)){
			//acquire the sheet, and then one header row, and a data row
			XSSFSheet sheet = workbook.getSheet(sheetName);
			XSSFRow headerRow = sheet.getRow(0);
			XSSFRow dataRow = sheet.getRow(rowNumber);

			//Get the number of columns
			int colCount = headerRow.getLastCellNum();

			//Populate the map
			for(int j=0; j<colCount; j++) {
				String key = headerRow.getCell(j).getStringCellValue();

				//Helps in storing the data as is 
				String value = formatter.formatCellValue(dataRow.getCell(j));

				dataMap.put(key,value);
			}	
		}catch(IOException e) {
			e.printStackTrace();
		}
		return dataMap;
	}
}