package com.employee;
import java.io.*;

public class SerandDes {
	public static void main(String[] args)throws IOException, ClassNotFoundException{
		FileOutputStream fos = new FileOutputStream("C:\\Users\\2481593\\eclipse-workspace\\Training\\src\\com\\employee\\emp.ser");
		ObjectOutputStream obs = new ObjectOutputStream(fos);
		obs.writeObject(new Emp(101,"kamal",18000));
		
		FileInputStream fis = new FileInputStream("C:\\\\Users\\\\2481593\\\\eclipse-workspace\\\\Training\\\\src\\\\com\\\\employee\\\\emp.ser");
		ObjectInputStream ois= new ObjectInputStream(fis);
		Emp e = (Emp)ois.readObject();
		System.out.println(e.eid+":::"+e.ename+":::"+e.esal);
	}

}
