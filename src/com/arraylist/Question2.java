package com.arraylist;

import java.util.ArrayList;

public class Question2 {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(23);
		list.add(65);
		list.add(43);
		list.add(23);
		list.add(78);
		
		//Print all elements using a normal for loop.
		
		for(int i = 0; i < list.size(); i++) {
			
			System.out.println(list.get(i));
			
		}
		
		System.out.println();
		
		//Print all elements using an enhanced for loop.
		
		for (Integer integer : list) {
			
			System.out.println(integer);
			
		}
		
		System.out.println();
		
       //Find the size of an ArrayList.
		
		System.out.println(list.size());
		
		System.out.println();
		
		//Check whether a particular element exists using contains().
		
		if(list.contains(43) == true)
			System.out.println("43 is exist in arraylist");
		else
			System.out.println("43 is not exist in arraylist");
		
	}

}
