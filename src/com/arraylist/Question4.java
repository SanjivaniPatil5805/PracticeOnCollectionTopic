package com.arraylist;

import java.util.ArrayList;

public class Question4 {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(54);
		list.add(43);
		list.add(32);
		list.add(65);
		list.add(77);
		list.add(90);
		
		System.out.println("Size : "+list.size());
		System.out.println("First elsement : "+list.getFirst());
		System.out.println("Last element : "+list.getLast());
	}

}
