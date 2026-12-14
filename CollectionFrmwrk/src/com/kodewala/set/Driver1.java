package com.kodewala.set;
/*
 * Contract Between Hashing and Equal:
     contract 1 :  If two Objects are (meaningful) equal then hash code must be same.
     
     contract 2 : If two Objects return same hash code, object may or may not be equal
      
 */
class person {
	
	private String name;

	public person(String name) {
		super();
		this.name = name;
	}
	
	@Override
	public int hashCode()
	{
		return 4451555;
	}
	
}
public class Driver1 {

	public static void main(String[] args) {

		//contract 1 :  If two Objects are equal then hash code must be same.
		String s1 = "Kodewala";
		String s2 = "Kodewala";
		
		System.out.println(s1.hashCode() + " and "+ s2.hashCode());
		
		//contract 2 : If two Objects return same hash code, object may or may not be equal.
		person p1 = new person("Aman");
		person p2 = new person("vijay");
		
		System.out.println(p1.hashCode() + " and " + p2.hashCode() + " is p1 and p2 equal? "+ p1.equals(p2));
		
	}

}
