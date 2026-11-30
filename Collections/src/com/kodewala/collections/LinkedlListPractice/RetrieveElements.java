package com.kodewala.collections.LinkedlListPractice;
/*
 * LinkedList :
				is good for insertion and deletion at the ends, 
 				but random access and searching require traversal.
 */
import java.util.LinkedList;

public class RetrieveElements {

	public static void main(String[] args) {
	
		LinkedList<String> product = new  LinkedList<String>();
		
		product.add("Laptop");
		product.add("Mobile");
		product.add("Keyboard");
		product.add("Mouse");
		product.add("Monitor");
		
		
		System.out.println(product.getFirst()); // Time complexity = 0(1)
		
		System.out.println(product.getLast()); // Time complexity = 0(1)
		
		System.out.println(product.get(2));  // Time complexity = 0(n)
		
		System.out.println(product.contains("Laptop")); // Time complexity = 0(n)

	}

}
