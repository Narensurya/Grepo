package com.bank;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class Fetch_CustApp {
	public static void main(String args[]) throws IOException {
		FileInputStream fis = new FileInputStream('C:\\Users\\2481593\\eclipse-workspace\\Training\\src\\com\\bank\cust.properties');
		int ch;
		while((ch=fis.read())!=-1) {
			System.out.println((char)ch);
		}
	fis.close();	
	}

}
