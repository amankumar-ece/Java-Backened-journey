package com.kodewala.collections.LinkedlListPractice;
/*
 * LinkedList:
 			is good for insertion and deletion at the ends, 
 			but random access and searching require traversal.
 */
import java.util.LinkedList;

public class RemoveElements {
	public static void main(String[] args) {
		
		LinkedList<String> name = new LinkedList<String>();
		
		name.add("Aman");
		name.add("Minu");
		name.add("Abhisek");
		name.add("Rahul");
		
		
		name.remove(0); // Time complexity = 0(1)
		
		
		name.remove(2); // Time complexity = O(n) in the general case, 
		 			   //	because LinkedList must traverse to the index.
		
		System.out.println(name);
	}

}
