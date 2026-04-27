package com.java8programs;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import javax.swing.text.AttributeSet.CharacterAttribute;

public class StringProgram {

	public static void main(String[] args) {
		
		// Reverse each character of a string Sentence  I/P= Java Programming Language  O/P=avaJ gnimmargorP egaugnaL
		
		 String firstprogram = "Java Programming Language";
		 String[] reverse = firstprogram.split(",");
		 String reverselist=Arrays.stream(reverse).map((i)->new StringBuilder(i).reverse().toString()).collect(Collectors.joining(" "));
		 System.out.println(reverselist);
		 
		 System.out.println("\n----1st Break--- \n");
       
		// Reverse a string word I/P= Programming  O/P= gnimmargorP
		 
		 String secondprogram = "Programming";
		 String[] convertarray = secondprogram.split(" ");
		 String characterreverseofaword= Arrays.stream(convertarray).map((i)-> new StringBuilder(i).reverse().toString()).collect(Collectors.joining(" "));
		 System.out.println("O/P: "+characterreverseofaword);
		 
		 System.out.println("\n----2nd Break--- \n");
		 
		 //Reverse  word of a String Sentence  I/P= Siddharth The Java Developer  O/P= Developer Java The Siddharth
		 
		 String thirdprogram = "Siddharth The Java Developer";
		 String[] convertIntoArray = thirdprogram.split(" ");
		 List<String> l= Arrays.stream(convertIntoArray).collect(Collectors.toList());
		 Collections.reverse(l);
		 String output = l.stream().collect(Collectors.joining(" "));
		 System.out.println("Output: "+output);
		 
		 System.out.println("\n----3rd Break--- \n");
		 
		 //Remove digit & white space and count the occurance of each character
		    String s5 = "SiddharthProgramming 12345";
		    Map<Character, Long> map=s5.chars().filter(ch->!Character.isDigit(ch)).filter(ch->!Character.isWhitespace(ch))
		    .mapToObj(ch-> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		    map.entrySet().stream().filter(ch-> ch.getValue()>=1).collect(Collectors.toList()).forEach(System.out::println);
		    
		    System.out.println("\n----4th Break--- \n");
		    
		  //First Non-Repeated Character: Given a string, find the first character that does not repeat anywhere in the string.   
		  //input: "swiss"  output: "w"
		    
		   String s6 = "swiss";
		   Map<Character, Long> map2= s6.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		   Optional<Character> notrepetitive  =map2.entrySet().stream().filter(e-> e.getValue()==1).map(e->e.getKey()).findFirst();
		   System.out.println("output: "+notrepetitive.get());
		   
		   System.out.println("\n----5th Break--- \n");

		  // First Repeated Character: Given a string, find the first character that appears more than once based on the order of appearance.
          // input: "programming"  output: "r"
		   
		   String s7 = "programming";
		   Map<Character, Long> collect = s7.chars().mapToObj(ch-> (char) ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		   Optional<Character> FirstRepetitiveCharacter = collect.entrySet().stream().filter(e-> e.getValue()>1).map(e->e.getKey()).findFirst();
		   System.out.println("output: "+FirstRepetitiveCharacter.get());
		   System.out.println("\n----6th Break--- \n");
		   
		   //Character Frequency: Given a string, return the frequency of each character present in the string.
		  // input: "banana" //output: {b=1, a=3, n=2}
		   
		   String s8 = "banana";
		   Map<Character, Long> collect2 = s8.chars().mapToObj(ch-> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		   System.out.println("Output: "+collect2);
		   
		   System.out.println("\n----7th Break--- \n");
		   
		   //Anagram Check: Given two strings, check whether they are anagrams of each other. Ignore case and spaces.
		   //input: "listen", "silent"  output: true
		   
		   String s9 = "listen";
		   String s10 = "silent";
		   Map<String, Long> collect13 = Arrays.stream(s9.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		   System.out.println("collect13="+collect13);
		   Map<String, Long> collect14 = Arrays.stream(s10.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		   
		   
		   
		   boolean flag = false;
		   Map<Character, Long> collect3 = s9.chars().mapToObj(ch-> (char) ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		   Map<Character, Long> collect4 = s10.chars().mapToObj(ch-> (char) ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		   if (collect13.equals(collect14))
		   {
			  flag = true;
			  
		   }
		   System.out.println("Strings are anagram:"+flag);
		   
		   System.out.println("\n----8th Break--- \n");
       
		   //Reverse Each Word in a Sentence: Given a sentence, reverse each word individually while preserving the word order.
		   //input: "Java streams are powerful"
		   //output: "avaJ smaerts era lufrewop"
		   
		   String ReverseEachWord = "Java streams are powerful";
		   String[] split = ReverseEachWord.split(" ");
		   String collect5 = Arrays.stream(split).map(e-> new StringBuilder(e).reverse().toString()).collect(Collectors.joining(" "));
           System.out.println("output: "+collect5);
           
           System.out.println("\n----9th Break--- \n");
		
           //Longest Word in a String: Given a sentence, find the longest word.If multiple words have the same maximum length, return the first one.
           //input: "Streams make Java expressive"
           //output: "expressive"
           
           String string = "Streams make Java expressive";
           String [] st = string.split(" ");
           String string2 = Arrays.stream(st).max((e1,e2) -> Integer.compare(e1.length(), e2.length())).get();
           
           String string4 = Arrays.stream(string.split(" ")).max(Comparator.comparingInt(String::length)).get();
           
           Optional<String> string5 = Arrays.stream(string.split(" ")).sorted(Comparator.comparingInt(String::length).reversed()).findFirst();
           
           
           System.out.println("output approach 1: "+string2);
           System.out.println("output approach 2: "+string4);
           System.out.println("output approach 3: "+string5.get());
           
           System.out.println("\n----10th Break--- \n");

           //Count Vowels and Consonants: Given a string, count the number of vowels and consonants. Ignore spaces and non-alphabetic characters.
           //input: "Hello World"   output: Vowels: 3, Consonants: 7
           
           String s11 = "Hello World" ;
           long count = Arrays.stream(s11.toLowerCase().split("")).filter(e->e.matches("[a-z]")).filter(e->!"aeiou".contains(e)).count();
           System.out.println("Consonatnt Count 1st approach="+count);
           Long consonatntCount = s11.chars().filter(ch->!Character.isWhitespace(ch)).filter(e->"aeiou".indexOf(e) == -1).count();
           Long Vowelscount = s11.chars().filter(ch-> !Character.isWhitespace(ch)).filter(e->"aeiou".indexOf(e) != -1).count();
           System.out.println("Consonatnt Count:"+consonatntCount+" && "+"Vowels count:"+Vowelscount);
           
           System.out.println("\n----11th Break---");
           
          // Remove Duplicate Characters: Given a string, remove duplicate and non duplicate characters while preserving the original order.
          // input: "programming"  &&  output: "progamin"  output = P, a, i, n, o
          
           String s12 = "Programming";
           Map<String, Long> collect7 = Arrays.stream(s12.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
           System.out.println(collect7);
           
           Map<Character, Long> collect6 = s12.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
           List<Character> duplicateCharacters = collect6.entrySet().stream().filter(e-> e.getValue()>1).map(e->e.getKey()).collect(Collectors.toList());
           System.out.println("DuplicateCharacters="+duplicateCharacters);
           
           List<Character> uniqueCharacters = collect6.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).collect(Collectors.toList());
           System.out.println("UniqueCharacters: "+uniqueCharacters);
           
           System.out.println("\n----12th Break--- \n");
           
           // sort the below list based on size
           List<String> l11 = Arrays.asList("BB","BBBB","BBB","BBBBB","B","B","AA");
           
           l11.stream().sorted(Comparator.comparingInt(String::length)).collect(Collectors.toList()).forEach(e->System.out.println(e));
           System.out.println("\n----13th Break--- \n");
           
           // Find the first character of the below string.
           String s13 = "Java Server Page";
           String firstCharacter = Arrays.stream(s13.split(" ")).map(e-> e.substring(0, 1)).collect(Collectors.joining());
           System.out.println("firstCharacter:"+firstCharacter);
           
           System.out.println("\n----14th Break--- \n");
           
           // Input "Bangladesh"  O/p= "Bynylydysy"
           
           String input = "Bangladesh";
           String collect8 = IntStream.range(0, input.length()).mapToObj(e->e%2==1?"y":String.valueOf(input.charAt(e))).collect(Collectors.joining(""));
           System.out.println("O/p="+collect8);
           
           System.out.println("\n----15th Break--- \n");
           
           // 2 strings are given below. O/P = "W1e2l3c4o5me"
           
           String input1 = "Welcome";
	       String input2 = "12345";
	       
	       StringBuilder sb= new StringBuilder();
	       for(int i=0;i<input1.length();i++)
	       {
	    	   sb.append(input1.charAt(i));
	    	   if(i<input2.length())
	    	   {
	    		   sb.append(input2.charAt(i));
	    	   }
	    	   
	       }
	       System.out.println("O/P="+sb);
	       
	       System.out.println("\n----16th Break--- \n");
  
	      // input ="swiss" find the first non repeated character in the string.
	       
	       String input3 = "swiss";
	       Map<String, Long> collect9 = Arrays.stream(input3.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	       String firstNonRepeatedCharacter = collect9.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).findFirst().get();
	       System.out.println("firstNonRepeatedCharacter="+firstNonRepeatedCharacter);
	       
	       System.out.println("\n----17th Break--- \n");
	       
	    // input ="swiss" find the second non repeated character in the string.
	       String input4 = "swiss";
	       Map<String, Long> collect10 = Arrays.stream(input3.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
	       String secondNonRepeatedCharacter = collect9.entrySet().stream().filter(e->e.getValue()==1).map(e->e.getKey()).skip(1).findFirst().get();
	       System.out.println("secondNonRepeatedCharacter="+secondNonRepeatedCharacter);
	       
	       System.out.println("\n----18th Break--- \n");
	       
		   //print all the substrings
	        String s1 = "ABC";
	       
	       String collect11 = IntStream.range(0, s1.length()).boxed().flatMap(i->IntStream.range(i+1, s1.length()+1).mapToObj(j->s1.substring(i, j))).collect(Collectors.joining(","));
	       System.out.println("allSubstrings="+collect11);
	       
	       System.out.println("\n----19th Break--- \n");
	       
	        //count of substrings
			 
			 long count1 = IntStream.range(0, s1.length()).boxed().flatMap(i->IntStream.range(i+1, s1.length()+1).mapToObj(j->s1.substring(i, j))).count();
			 System.out.println("count of all substrings="+count1);
			 
			 System.out.println("\n----20th Break--- \n");
			 
			 //sum of all substrings
			 int sum = IntStream.range(0, s1.length()).boxed().flatMap(i->IntStream.range(i+1, s1.length()+1).mapToObj(j->s1.substring(i, j))).mapToInt(String::length).sum();
			 System.out.println("sum of the length od substring="+sum);
			 
			 System.out.println("\n----21st Break--- \n");
			 
			 //Print longest substring
			  String longestsubstring = IntStream.range(0, s1.length()).boxed().flatMap(i->IntStream.range(i+1, s1.length()+1).mapToObj(j->s1.substring(i,j))).max(Comparator.comparingInt(String::length)).get();
		     System.out.println("longestsubstring="+longestsubstring);
		     
		     System.out.println("\n----22nd Break--- \n");
			 
			 //Print smallest substring
		     String smallestsubstring = IntStream.range(0, s1.length()).boxed().flatMap(i->IntStream.range(i+1,s1.length()+1).mapToObj(j->s1.substring(i,j))).min(Comparator.comparingInt(String::length)).get();
			 System.out.println("smallestsubstring="+smallestsubstring);
	       
			 System.out.println("\n----23rd Break--- \n");
			 
			 //Find the index of first non repeated character and second non repeating character
			 
			 String s2 ="ssiddharth";
			 Map<String, Long> collect12 = Arrays.stream(s2.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
             System.out.println("printing map ="+collect12);
             List<Entry<String, Long>> collect15 = collect12.entrySet().stream().filter(e->e.getValue()==1).collect(Collectors.toList());
			 System.out.println("printing map whose occurance is only once ="+collect15);
			 
             Integer index = collect12.entrySet().stream().filter(e->e.getValue()==1).map(e->s2.indexOf(e.getKey())).findFirst().orElse(-1);
	         System.out.println("Character="+s2.charAt(index)+" & index of first non repeated is "+index);
	        
	         Integer integer = collect12.entrySet().stream().filter(e->e.getValue()==1).map(e->s2.indexOf(e.getKey())).skip(1).findFirst().orElse(-1);
	         System.out.println("Character="+s2.charAt(integer)+" & index of second non repeating charcter is "+integer);
	}
	
}
