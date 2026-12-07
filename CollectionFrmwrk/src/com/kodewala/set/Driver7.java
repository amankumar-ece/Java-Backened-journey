package com.kodewala.set;
/*
 * LinkedHashSet : maintain the order
 *                It allow one Null.
 *                
 * List: List will allow multiple NUll.
 */
import java.util.LinkedHashSet;

public class Driver7 {
	 /**
	 * @param args
	 */
	public static void main(String[] args) {
		
		 LinkedHashSet<String> set = new LinkedHashSet<String>();
		 
		 set.add("BLR");
		 set.add("CH");
		 set.add("Ahmedabad");
		 set.add("Hyderabad");
		 
		 System.out.println(set);
	}

}
