package com.DemoWebShop_GenericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	public String readDataFromPropertyFile(String Key) throws IOException {
		
		FileInputStream fis=new FileInputStream(FrameWorkConstants.propertyfilepath);
		Properties pro=new Properties();
		pro.load(fis);
		String value = pro.getProperty(Key);
		return value;
	}

	public String readDataFromExcelFile(String sheetname, int rownum, int cellnum) throws EncryptedDocumentException, IOException {

		FileInputStream fis=new FileInputStream(FrameWorkConstants.excelfilepath);
		Workbook wb=WorkbookFactory.create(fis);
		String value = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
		return value;
	}
}
