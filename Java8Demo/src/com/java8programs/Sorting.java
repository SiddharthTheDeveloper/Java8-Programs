package com.java8programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Sorting {

	public static void main(String[] args) {

		List<Integer> sorting = new ArrayList<Integer>();
		sorting.add(5);
		sorting.add(25);
		sorting.add(15);
		sorting.add(45);
		sorting.add(35);
		
		List ascending = sorting.stream().sorted().collect(Collectors.toList());
		List descending1stapprocah = sorting.stream().sorted((e1,e2)->-e1.compareTo(e2)).toList();
		List descending2ndapprocah = sorting.stream().sorted((e1,e2)->e2.compareTo(e1)).toList();
		System.out.println("---Break 1---");
		System.out.println(ascending);
		System.out.println("---Break 2---");
		System.out.println(descending1stapprocah);
		System.out.println("---Break 3---");
		System.out.println(descending2ndapprocah);
		System.out.println("---Break 4---");
		sorting.stream().sorted((e1,e2)->e2.compareTo(e1)).toList().forEach(System.out::println);
		 System.out.println("---Break 5---");
		sorting.stream().sorted((e1,e2)->e2.compareTo(e1)).toList().forEach(e->System.out.println(e));
		
		List<String> stringSorting = Arrays.asList("BBBBB","AAAA","CCCCCC","FF","EEE");
		List<String> ascedinglist = stringSorting.stream().sorted().toList();
		System.out.println("---Break 6---");
		System.out.println(ascedinglist);
		System.out.println("---Break 7---");
		stringSorting.stream().sorted().toList().forEach(e->System.out.println(e));
		List<String> descendinglist =stringSorting.stream().sorted((i1,i2)->-i1.compareToIgnoreCase(i2)).toList();
		System.out.println("---Break 8---");
        System.out.println(descendinglist);
        System.out.println("---Break 9---");
        stringSorting.stream().sorted((i1,i2)->-i1.compareToIgnoreCase(i2)).toList().forEach(System.out::println);
        System.out.println("---Break 10--- \n");
        
       Comparator<String> c= (s1,s2)->{
    	   int l1 = s1.length();
    	   int l2= s2.length();
    	   if (l1>l2) return 1;
    	   else if (l1<l2) return -1;
    	   else return s1.compareTo(s2);
       };
      
       stringSorting.stream().sorted(c).toList().forEach(e1->System.out.println(e1));
       List<String> increasedlength = stringSorting.stream().sorted(c).toList();
       System.out.println("---Break 11---");
       System.out.println(increasedlength);
       
       Comparator<String> c1= (s1,s2)->{
    	   int l1 = s1.length();
    	   int l2= s2.length();
    	   if (l1>l2) return -1;
    	   else if (l1<l2) return 1;
    	   else return s1.compareTo(s2);
       };
       stringSorting.stream().sorted(c).toList().forEach(e1->System.out.println(e1));
       List<String> decreasedlength = stringSorting.stream().sorted(c1).toList();
       System.out.println("---Break 12---");
       System.out.println(decreasedlength);
	}

}
