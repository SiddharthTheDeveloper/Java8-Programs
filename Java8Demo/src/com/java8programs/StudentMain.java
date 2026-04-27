package com.java8programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StudentMain {
	public static void main(String[] args) {

		List<Student> list = Arrays.asList(new Student(1, "Alice", "CS", 85.5), new Student(2, "Bob", "Math", 72.0),
				new Student(3, "Charlie", "CS", 91.0), new Student(4, "David", "Physics", 66.5),
				new Student(5, "Eva", "Math", 78.0));
		
		 //How many  employee are there ?
		long count = list.stream().count();
		System.out.println("count of students="+count);
		System.out.println("\n----- break------\n");

		// Print all student names using forEach + lambda.
		list.stream().collect((Collectors.toList())).forEach(e -> System.out.println(e));
		List<String> collect = list.stream().map(e -> e.getName()).collect(Collectors.toList());
		System.out.println("Students name:" + collect);
		System.out.println("\n-----1st break------\n");
		
		// Get all students name with marks > 75 .
		List<String> collect2 = list.stream().filter(e -> e.getMarks() > 75).map(Student::getName)
				.collect(Collectors.toList());
		System.out.println("Students having more than 75=" + collect2);
		System.out.println("\n-----2nd program break------\n");
		
		//Sort students by marks ascending
		List<Student> collect3 = list.stream().sorted(Comparator.comparingDouble(Student::getMarks)).collect(Collectors.toList());
        collect3.forEach(e->System.out.println(e.getName()+"="+e.getMarks()));
        System.out.println("\n-----3rd program break------\n");
        
        //Sort students by marks descending
        list.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed()).
        collect(Collectors.toList()).forEach(e->System.out.println(e.getName()+"="+e.getMarks()));
        System.out.println("\n-----4th program break------\n");
        
        //Find the student with the highest marks
        Student student = list.stream().max(Comparator.comparingDouble(Student::getMarks)).get();
        System.out.println("student having hightest marks using max: "+student.getName()+"="+student.getMarks());
        
        Student student2 = list.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed()).findFirst().get();
        System.out.println("Student having hightest marks using sorting: "+student2.getName()+"="+student2.getMarks());
        System.out.println("\n-----5th program break------\n");
        
        //Find the student with the 2nd highest marks
        Student student3 = list.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed()).skip(1).findFirst().get();
        System.out.println("Student having 2nd hightest mark: "+student3.getName()+"="+student3.getMarks());
        System.out.println("\n-----6th program break------\n");
        
        // Find the average marks of all students
      Double collect4 = list.stream().collect(Collectors.averagingDouble(Student::getMarks));
      System.out.println("Average marks of all student:"+collect4);
      System.out.println("\n-----7th program break------\n");
      
      // Find the group of student by subject
      Map<String, List<Student>> collect5 = list.stream().collect(Collectors.groupingBy(Student::getSubject));
      collect5.forEach((e1,e2) ->
      {
    	 System.out.println("subject name:"+ e1); 
    	 e2.forEach(s->System.out.println(s.getName()+"="+ s.getMarks()));
      });
      System.out.println("\n-----8th program break------\n");
      
       //Find the top 3 students by marks 
      List<Student> collect6 = list.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed()).limit(3).collect(Collectors.toList());
      collect6.forEach((e)->System.out.println(e.getName()+"="+e.getMarks())); 
      System.out.println("\n-----9th program break------\n");
      
      //Average marks in  Each subject
      Map<String, Double> collect7 = list.stream().collect(Collectors.groupingBy(Student::getSubject,Collectors.averagingDouble(Student::getMarks)));
        System.out.println(collect7);
        System.out.println("\n-----10th program break------\n");
      // Lowest mark in math subject
        
        Student student4 = list.stream().filter(e-> "Math".equals(e.getSubject())).min(Comparator.comparingDouble(Student::getMarks)).get();
        System.out.println("Lowest mark in math"+student4);
        System.out.println("\n-----11th program break------\n");
        
        //Count student in each subject
        Map<String, Long> collect8 = list.stream().collect(Collectors.groupingBy(Student::getSubject,Collectors.counting()));
        System.out.println(collect8);
        
        

List<StudentDemo> students = new ArrayList<>();

        students.add(new StudentDemo(1, "Alice",
                Map.of("Maths", 85, "Science", 90, "English", 80)));

        students.add(new StudentDemo(2, "Bob",
                Map.of("Maths", 75, "Science", 70, "English", 78)));

        students.add(new StudentDemo(3, "Charlie",
                Map.of("Maths", 95, "Science", 92, "English", 88)));
        
       List<StudentDemo> collect9 = students.stream().sorted(Comparator.comparing(e->e.getSubjectMarks().keySet().iterator().next())).collect(Collectors.toList());

        System.out.println(collect9);
	}

}
