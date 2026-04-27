package com.java8programs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeMain {

	public static void main(String[] args) {
		List<Employee> employeeList = new ArrayList<>();

		// Adding sample employees
		employeeList.add(new Employee(101, "Alice", 28, "Female", "HR", 2018, 45000));
		employeeList.add(new Employee(102, "Bob", 32, "Male", "Sales", 2016, 55000));
		employeeList.add(new Employee(103, "Charlie", 24, "Male", "Product Development", 2020, 60000));
		employeeList.add(new Employee(104, "Diana", 30, "Female", "Product Development", 2017, 70000));
		employeeList.add(new Employee(105, "Ethan", 35, "Male", "Finance", 2015, 80000));
		employeeList.add(new Employee(106, "Fiona", 29, "Female", "Sales", 2019, 52000));
		employeeList.add(new Employee(107, "George", 24, "Male", "Product Development", 2021, 58000));
		employeeList.add(new Employee(108, "Hannah", 27, "Female", "HR", 2022, 47000));

		// How many employee are there ?
		Long totoalempCount = employeeList.stream().count();
		System.out.println("totoalempCount=" + totoalempCount);

		System.out.println("\n----1st Break---");

		// How many male and female employees are there in the organization?
		Map<String, Long> map = employeeList.stream()
				.collect(Collectors.groupingBy(e -> e.getGender(), Collectors.counting()));
		System.out.println("map=" + map);

		System.out.println("\n----2nd Break---");

		// Average Salary of Each Department
		Map<String, Double> avgsalary = employeeList.stream().collect(
				Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
		System.out.println("avgsalary=" + avgsalary);

		System.out.println("\n----3rd Break---");

		// Youngest Male Employee in Product Development
		Employee employee = employeeList.stream().filter(e -> e.getGender().equals("Male"))
				.filter(e -> e.getDepartment().equals("Product Development"))
				.min(Comparator.comparingInt(e -> e.getAge())).get();

		System.out.println("Youngest male +=" + employee.getName() + "=age=" + employee.getAge());

		System.out.println("\n----4th Break---");

		// Count employees in each department

		Map<String, Long> employeecount = employeeList.stream()
				.collect(Collectors.groupingBy(e -> e.getDepartment(), Collectors.counting()));
		System.out.println("employeecount=" + employeecount);

		System.out.println("\n---- 5th Break---");

		// HightestPaid employee
		Employee hightestpaid = employeeList.stream().max(Comparator.comparingDouble(Employee::getSalary)).get();

		System.out.println(
				"HightestPaid employeeName=" + hightestpaid.getName() + " &  his salary=" + hightestpaid.getSalary());

		Optional<Employee> emp1 = employeeList.stream()
				.sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).findFirst();
		System.out.println("HightestPaid employeeName using sorting" + emp1.get());

		System.out.println("\n---- 6th Break---");

		Comparator<Employee> c = (s1, s2) -> {

			double salary1 = s1.getSalary();
			double salary2 = s2.getSalary();

			if (salary1 > salary2)
				return -1;
			else if (salary1 < salary2)
				return 1;
			else
				return 0;
		};

		Optional<Employee> first2 = employeeList.stream().sorted(c).findFirst();
		System.out.println("Hightest paid using comparator traditional sorting =" + first2.get().getSalary()
				+ " & emp name= " + first2.get().getName());

		System.out.println("\n---- Break---");

		// Lowestpaid salary employee
		Employee lowestpaid = employeeList.stream().min(Comparator.comparingDouble(Employee::getSalary)).get();
		System.out.println(
				"Lowestpaid employeeName=" + lowestpaid.getName() + " &  his salary=" + lowestpaid.getSalary());

		Optional<Employee> emp = employeeList.stream().sorted(Comparator.comparingDouble(e -> e.getSalary()))
				.findFirst();

		System.out.println("Lowestpaid employeeName using sorting" + emp.get());

		System.out.println("\n---- 7th Break---");

		// Lowest salary in each department
		Map<String, Optional<Employee>> lowestsalary = employeeList.stream().collect(Collectors.groupingBy(
				Employee::getDepartment, Collectors.minBy(Comparator.comparingDouble(Employee::getSalary))));

		System.out.println("lowestsalary=" + lowestsalary);

		System.out.println("\n---- 8th Break---");

		// Find 2nd lowest id
		Optional<Employee> first = employeeList.stream().sorted(Comparator.comparingInt(Employee::getId)).skip(1)
				.findFirst();

		System.out.println("2nd lowest id=" + first.get());

		System.out.println("\n---- 9th Break---");

		// find second hightest salaried employee
		Optional<Employee> collect = employeeList.stream()
				.sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).skip(1).findFirst();
		System.out.println("second hightest salaried employee=" + collect.get());

	}
}
