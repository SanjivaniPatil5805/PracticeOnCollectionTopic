package com.collection.methods;

import java.util.ArrayList;
import java.util.Arrays;

public class CollectionsClassMethods {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(50, 40, 34, 65, 23, 40));
        System.out.println(list);

//		// Sorts elements in ascending order.
//		Collections.sort(list);
//		System.out.println(list);
//		// Output : [23, 34, 40, 40, 50, 65]
		

//		// Reverse the existing order of elements.
//		Collections.reverse(list);
//		System.out.println(list);
//		//Output : [40, 23, 65, 34, 40, 50]
		

//		// Randomly change the order of elements.
//		Collections.shuffle(list);
//		System.out.println(list);
//		//Output : [34, 50, 65, 40, 23, 40]
		

//		// Returns the largest and smallest elements.
//		int max = Collections.max(list);
//		int min = Collections.min(list);
//		System.out.println(max + " " + min);
//		// Output : 65 23

		
//		// Counts how many times an element appears.
//		int count = Collections.frequency(list, 40);
//		System.out.println(count);
//		// Output : 2
		

//		// Swap two elements using their indexes.
//		Collections.swap(list, 0, 2);
//		System.out.println(list);
//		//Output : [34, 40, 50, 65, 23, 40]

		
//		//Replace all occurrences of a particular element.
//		Collections.replaceAll(list, 40, 45);
//		System.out.println(list);
//		//Output : [50, 45, 34, 65, 23, 45]
        
        
//       //Replace every element with the same value.
//        Collections.fill(list, 100);
//        System.out.println(list);
//        //Output : [100, 100, 100, 100, 100, 100]
        
        
//        //Copies elements from one list into another.
//        ArrayList<Integer> copy = new ArrayList<Integer>(Arrays.asList(0, 0, 0, 0, 0, 0));
//        Collections.copy(copy, list);
//        System.out.println(copy);
//        //Output : [50, 40, 34, 65, 23, 40]
        
//        //Searches for an element in a sorted list.
//        Collections.sort(list);
//        int index = Collections.binarySearch(list, 34);
//        System.out.println(index);
//        //Output : 1
        
        

		
	}

}
