package com.arraylist;

import java.util.ArrayList;

public class Question3 {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(54);
		list.add(43);
		list.add(32);
		list.add(65);
		list.add(77);
		list.add(90);
		
		list.add(5, 45);
		
		list.remove(0);
		
		System.out.println(list);
		
	}

}
