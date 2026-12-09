package com.arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Question7 {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<Integer>();

		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of the ArrayList : ");
		int size = sc.nextInt();

		System.out.println("Enter elements of array : ");

		for (int i = 0; i < size; i++) {
			
			int element = sc.nextInt();
			list.add(element);

		}

		System.out.println("ArrayList : " + list);
		list.sort(null);
		System.out.println("Sorted ArrayList : " +list);
		
		sc.close();

	}

}
