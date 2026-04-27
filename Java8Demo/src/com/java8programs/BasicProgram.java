package com.java8programs;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class BasicProgram {

	public static void main(String[] args) {
    List<Integer> filterlist = new ArrayList<Integer>();
    filterlist.add(3);
    filterlist.add(6);
    filterlist.add(2);
    filterlist.add(5);
    filterlist.add(4);
    List<Integer> newfiltelist =filterlist.stream().filter(e->e%2==0).collect(Collectors.toList());
    System.out.println(newfiltelist);
    filterlist.stream().filter(e->e%2==0).collect(Collectors.toList()).forEach(System.out::println);
    filterlist.stream().map(e->e+5).collect(Collectors.toList()).forEach(e->System.out.println(e));
	
    int maxValue =filterlist.stream().max((e1,e2)->e1.compareTo(e2)).get();
    System.out.println("Maxvalue="+maxValue);
    int minvalue = filterlist.stream().min((e1,e2)->e1.compareTo(e2)).get();
    System.out.println("Minvalue="+minvalue);
    
    long count = filterlist.stream().count();
    System.out.println(count);
    
    List<String> stringdemo = List.of("Java","DotNet","Python","React","Angular");
    stringdemo.stream().filter(e->e.startsWith("A")).collect(Collectors.toList()).forEach(i->System.out.println(i));
    
          
	}

}
