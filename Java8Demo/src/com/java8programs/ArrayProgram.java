package com.java8programs;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ArrayProgram {

	public static void main(String[] args) {
		
		// 1. Find the second smallest number in an array.
		int [] sorting = {2,6,4,3,5,6,7,8};
		Optional<Integer> smallest = Arrays.stream(sorting)
				.boxed()  // convert int to Integer
				.sorted().skip(1).findFirst();
		System.out.println("SecondLargestNumber"+smallest.get());
		System.out.println("\n---1st program break");
		
		// 2. Write a Java program to check the equality of two arrays?
		
		int [] a = {5,7,9,3,2,4};
		int [] b = {5,7,9,3,2,4};
		
		Map<Integer, Long> collect = Arrays.stream(a).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		Map<Integer, Long> collect2 = Arrays.stream(b).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		boolean flag = false;
		if (collect.equals(collect2))
		{
			flag =true;
		}
     System.out.println("Equality of two arrays:"+flag);
     System.out.println("\n---2nd program break");
     
     // 3.Find the Duplicate elements of the Arrays
     int [] dupe = {2,6,4,3,5,6,7,8,7,8,6,4,5,6,6};
 	 Map<Integer, Long> duplicate = Arrays.stream(dupe).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
 	 List<Integer> duplicatelist = duplicate.entrySet().stream().filter(e->e.getValue()>1).map(e->e.getKey()).collect(Collectors.toList());
 	 System.out.println("Duplicate elements are:"+duplicatelist);
 	 System.out.println("\n---3rd program break");
 	 
 	 // 4.How to merge to arrays ?
 	 int[] arr1 = {1,3,5,7,8};
 	 int[] arr2 = {2,4,6,8,3};
 	 int[] mergedarray = Stream.of(arr1,arr2).flatMapToInt(ar-> Arrays.stream(ar)).sorted().distinct().toArray();
 	 System.out.println("mergedarray="+Arrays.toString(mergedarray));
 	 System.out.println("\n---4th program break");
 	 
 	 // 5. Write a Java program to find Largest and second Largest element in an integer array?
 	 int[] array = {3,7,8,9,4,2,6,1,5};
 	Integer integer = Arrays.stream(array).boxed().max(Comparator.comparingInt(Integer::intValue)).get();
 	System.out.println("Largest number: "+integer);
 	Optional<Integer> secondLargest = Arrays.stream(array).boxed().sorted((e1,e2)-> e2.compareTo(e1)).skip(1).findFirst();
 	Optional<Integer> largest = Arrays.stream(array).boxed().sorted((e1,e2)-> e2.compareTo(e1)).findFirst();
 	int[] arrayy = Arrays.stream(array).boxed().sorted((e1,e2)-> e2.compareTo(e1)).limit(2).mapToInt(e -> e).toArray();
 	System.out.println("Largest: "+largest.get());
 	System.out.println("SecondLargest: "+secondLargest.get());
 	System.out.println("largest number using array: "+arrayy[0]);
 	System.out.println("second largest number using array: "+arrayy[1]);
 	
 	int[] reversearray = {3,7,8,9,4,2,6,1,5};
 	int[] reverse = Arrays.stream(reversearray).boxed().sorted(Collections.reverseOrder()).mapToInt(ch -> ch).toArray();
 	System.out.println("Reverse output:"+Arrays.toString(reverse));
 	
	// Write a program to find and print all pairs of elements in an array whose sum
	// equals a given target value.
	int[] intsum = { 4, 6, 5, -10, 8, 5, 20 };
	int target = 10;
	System.out.println("length=" + intsum.length);
	System.out.println("Pairs of elements whose sum is " + target + ":");

	for (int i = 0; i < intsum.length; i++) {
		for (int j = i + 1; j < intsum.length; j++) {
			if (intsum[i] + intsum[j] == target) {

				System.out.println("[" + intsum[i] + " + " + intsum[j] + "]" + " = " + target);
			}
		}
	}
	// prints all pairs of numbers in the array that sum to 6. The output is [3,3],
	// [2,4], [5,1], [10,-4].
	int[] intarray = { 3, 2, 4, 3, 5, 1, 6, 7, 10, -4 };
	int sum = 6;
	System.out.println(intarray.length);

	for (int i = 0; i < intarray.length; i++) {
		for (int j = i + 1; j < intarray.length; j++) {
			if (intarray[i] + intarray[j] == sum) {
				System.out.print("[" + intarray[i] + "," + intarray[j] + "]");
			}
		}
	}
	 System.out.println("\n----14th Break--- \n");
	int[] intarray1 = { 3, 2, 4, 3, 5, 1, 6, 7, 10, -4 };
	int sum1 = 6;
	
	for (int i=0; i<intarray1.length;i++)
	{
		for(int j =i+1;j<intarray1.length;j++)
		{
			if (intarray1[i]+intarray1[j]==sum1)
			{
				System.out.println("["+intarray1[i]+","+ intarray1[j]+"]");
			}
		}
	}

	}

}
