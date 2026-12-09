package com.arraylist;

import java.util.ArrayList;

public class Question6 {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(23);
		list.add(65);
		list.add(43);
		list.add(23);
		list.add(78);
		
		for (Integer integer : list) {
			
			System.out.println(integer);
			
		}

	}

}
