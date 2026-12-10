package com.kodewala.set1;
/*
 * Doing External Sorting
 * 
 * What is the Difference Between comparable and comparator ?
 */
import java.util.Comparator;

public class FirstNameComperator  implements Comparator<Employee>
{

	@Override
	public int compare(Employee o1, Employee o2) 
	{
		return o1.firstName.compareTo(o2.firstName);
	}	


}
