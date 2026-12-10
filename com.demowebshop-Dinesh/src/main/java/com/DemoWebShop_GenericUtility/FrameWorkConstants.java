package com.DemoWebShop_GenericUtility;

public interface FrameWorkConstants {
	
	JavaUtility javaut=new JavaUtility();
	
	static String propertyfilepath="./src/test/resources/testData/data.properties";
	
	static String excelfilepath="./src/test/resources/testData/testdata.xlsx";
	
	static String screenshotpath="./Screenshots/"+javaut.LocalDateandTime()+".png";
	
	static String reportspath="./Reports/"+javaut.LocalDateandTime()+".html";

}
