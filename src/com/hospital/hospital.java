package com.hospital;
import java.io.FileInputStream;
import java.io.*;
import java.util.*;

public class hospital {
	public static void main(String[] args)throws IOException{
		FileInputStream fis = new FileInputStream("C:\\Users\\2481593\\eclipse-workspace\\Training\\src\\com\\hospital\\patient.properties");
		FileInputStream fis2 = new FileInputStream("C:\\Users\\2481593\\eclipse-workspace\\Training\\src\\com\\hospital\\doctor.properties");
		FileInputStream fis3 = new FileInputStream("C:\\Users\\2481593\\eclipse-workspace\\Training\\src\\com\\hospital\\appointment.properties");
		SequenceInputStream sq1 = new SequenceInputStream(fis,fis2);
		SequenceInputStream sq2 = new SequenceInputStream(sq1,fis3);
		int ch;
		while((ch=sq2.read())!=-1) {
			System.out.println((char)ch);
		}
		sq2.close();
	}
	

}
