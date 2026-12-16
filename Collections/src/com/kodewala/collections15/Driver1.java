package com.kodewala.collections15;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Iterator;

public class Driver1 {
	public static void main(String[] args) {
		
	//	List<String> list = new ArrayList<String>();
		
		CopyOnWriteArrayList <String> list  = new CopyOnWriteArrayList<String>();
		list.add("Delhi");
		list.add("Bangalore");
		list.add("Gurugram");
		list.add("Ahmedabad"); // modCount = 4 , expected modCount = 4
		
	Iterator<String>  itr = list.iterator();
		
		while(itr.hasNext())
		{
			String element = itr.next();
			
			// remove the element at index 2nd
		    //  list.remove(2); // modCount = 5
			
			System.out.println(element);
			list.add("Mumbai");
		}
	}

}
