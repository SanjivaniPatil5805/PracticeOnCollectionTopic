package com.arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Question5 {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<Integer>();

		list.add(54);
		list.add(43);
		list.add(32);
		list.add(65);
		list.add(77);
		list.add(90);
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an integer value : ");
		int element = sc.nextInt();
		
		if(list.contains(element))
			System.out.println(element+" is exist in List.");
		else
			System.out.println(element+" is not exist in List.");
		
		sc.close();
		

	}

}
