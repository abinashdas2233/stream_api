package com.practicequestion2;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class Ex6 {

	public static void main(String[] args) {
		// Group employees by department
		List<Employee>list=Arrays.asList(new Employee("abinash",5000.00,"dev"),new Employee("kanha",65000.00,"dev"),new Employee("dinesh",45000.00,"hr"),new Employee("raj",15000.00,"dev"));
		Map<String, List<Employee>> res =
		        list.stream()
		            .collect(Collectors.groupingBy(e -> e.dept));

		res.entrySet()
		   .stream()
		   .map(e -> e.getValue()
		              .stream()
		              .map(emp -> emp.name)
		              .collect(Collectors.toList()))
		   .forEach(System.out::println);

	}

}
