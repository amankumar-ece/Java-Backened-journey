package com.kodewala.collections4;

import java.util.LinkedList;

public class Driver {

	public static void main(String[] args) {
		LinkedList<String>  list = new LinkedList<String>();
		
		list.add("Aman");
		list.add("Rahul");
		list.add("Abhi");
		list.add("Aman");
		list.add("dev");
		
		System.out.println("list:" + list);
		list.add(3, "Rohit");
		
		System.out.println("List: "+ list);
	}

}
