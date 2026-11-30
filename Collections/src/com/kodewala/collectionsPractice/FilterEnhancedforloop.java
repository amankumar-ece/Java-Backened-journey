package com.kodewala.collectionsPractice;

import java.util.ArrayList;

public class FilterEnhancedforloop {

	public static void main(String[] args) {
		
		ArrayList<Integer> price = new ArrayList<Integer>();
		
		price.add(2500);
		price.add(1000);
		price.add(4000);
		price.add(1500);
		price.add(6000);
		
		for (Integer  currentPrice : price) {
			
			if(currentPrice > 2000);
			{
				System.out.println(currentPrice);
			}
			
		}
	}
}
