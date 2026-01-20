package com.crm.FileUtility;

import java.time.LocalDateTime;
import java.util.Random;

public class GenerateDynamicdata {
	public static String nameWithDateAndTime(String name) {
		String date =LocalDateTime.now().toString().replace(':', '-');
		return name+date;
		
	}
	public static String dynmicName(String name) {
		Random r = new Random();
		int num = r.nextInt(10000);
		return name+num;
	}
	


}
