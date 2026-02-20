package com.employee;
import java.io.Serializable;

public class Emp implements Serializable {
	int eid;
	String ename;
	double esal;
	public Emp(int eid, String ename, int esal) {
		this.eid=eid;
		this.ename=ename;
		this.esal=esal;
	}
	
	
}
