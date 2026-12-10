package com.DemoWebShop_GenericUtility;

import java.time.LocalDateTime;

public class JavaUtility {
	
	public String LocalDateandTime() {
		
		String value = LocalDateTime.now().toString().replace(".","").replace("-","").replace(":","");
		return value;
	}

}
