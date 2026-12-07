package com.kodewala.set;
/*
 * TreeSet and TreeMap will not allow Null.
 */
import java.util.TreeSet;

public class Driver8 {
	public static void main(String[] args) {
		
		TreeSet<String> ts = new TreeSet<String>();
		
		ts.add("BLR");
		ts.add("AHM");
		ts.add("DEL");
		ts.add("CH");
		ts.add("CHENNAI");
		ts.add("MYSORE");
		ts.add("MYSORE");
		ts.add("KOL");
		ts.add("MUMBAI");
		ts.add(null);
		
		System.out.println(ts);
	
	}
}
