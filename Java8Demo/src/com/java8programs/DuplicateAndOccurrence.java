package com.java8programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class DuplicateAndOccurrence {

	public static void main(String[] args) {
		
		List<Integer> mainlist = Arrays.asList(3,2,6,8,5,8,2,9,6);
		
		List<Integer> collect = mainlist.stream().distinct().collect(Collectors.toList());
		System.out.println(collect);
		
		//find a collection to add only unique number o/p= [2, 3, 5, 6, 8, 9]
		
		Set<Integer> uniquelist=   mainlist.stream().collect(Collectors.toSet());
		System.out.println("collection of only unique number="+uniquelist);
		
		//Find Duplicate from the mainlist
		
		Set<Integer> newlist = new HashSet<Integer>();
	    List<Integer> findDuplicateList=   mainlist.stream().filter(e->!newlist.add(e)).collect(Collectors.toList());
	    System.out.println("FindDuplicate List"+findDuplicateList);
	    
	    //Find the occurrence of each characters in the mainlist
	    
        Map<Integer,Long> occurancemap =mainlist.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        occurancemap.forEach((key,value)->System.out.println("Key="+key+" value="+value));
        List<Entry<Integer, Long>> occurancelist=  occurancemap.entrySet().stream().filter(l->l.getKey()>1).collect(Collectors.toList());
        System.out.println("occurancelist="+occurancelist);
        
        //Find the occurrence of duplicate characters in the mainlist
        
        Map<Integer,Long> duplicatecharacters =mainlist.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        List<Entry<Integer, Long>> duplicatelist=  duplicatecharacters.entrySet().stream().filter(l->l.getValue()>1).collect(Collectors.toList());
        System.out.println("duplicatelist="+duplicatelist);
        
        //Find the occurrence of duplicate string in the list
        List<String> stringlist= Arrays.asList("AA","BB","CC","DD","EE","FF","AA","FF","CC");
        Map<String, Long> occuranceOfduplicatemap=  stringlist.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        List<Entry<String, Long>>occuranceOfduplicatelist = occuranceOfduplicatemap.entrySet().stream().filter(e->e.getValue()>1).collect(Collectors.toList());
        System.out.println("occuranceOfduplicatelist="+occuranceOfduplicatelist);
        
        //Find the occurrence of  each string in the list
        List<Entry<String, Long>> occuranceOflistInStringObject = occuranceOfduplicatemap.entrySet().stream().filter(e->e.getValue()>=1).collect(Collectors.toList());
        System.out.println("occuranceOflistInStringObject="+occuranceOflistInStringObject);
        
        
      List<Integer> list  = Arrays.asList(100,200,300,400,400,500);
      Integer integer = list.stream().sorted(Comparator.comparingInt(Integer::intValue)).skip(2).findFirst().get();
      System.out.println(integer);

	}

}


