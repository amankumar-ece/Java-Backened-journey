package com.kodewala.collections15;
/*
 * Difference between normal ArrayList vs Arrays.asList
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Driver {
	public static void main(String[] args) {
		
		// 1st
		List<String> list = new ArrayList<String>();
		
		// 2nd
		List<String> list1 = Arrays.asList("BLR","DL" ,"MUB"); // 3 Elements --> Fixed Capacity
		
		// trying to modify it
		list1.set(2, "Mysore");
		
		System.out.println(list1);
		
		List<String> unmodifiableList = Collections.unmodifiableList(list); // Read only
		unmodifiableList.set(0, "Something");
	} 

}
