package com.crm.UtilityClass;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {
	public static String todayDate(String pattern) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		return (LocalDateTime.now()).format(formatter);
	} 
	public static String plusDate(String pattern,int Dates) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		return ((LocalDateTime.now()).plusDays(Dates)).format(formatter);
	}
	public static String dynEmail(long bount,String name) {
		Random r=new Random();
		long num = r.nextLong(bount);
		return name+num+"@gmail.com";
	}
	public static String dynDateAndTime(String name) {
		String datetime = LocalDateTime.now().toString().replaceAll(":","-");
		return name+datetime;
	}
}
