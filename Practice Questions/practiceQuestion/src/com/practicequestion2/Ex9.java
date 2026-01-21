package com.practicequestion2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Ex9 {

	public static void main(String[] args) {
		// Top 3 highest paid employees
		List<Employee>list=Arrays.asList(new Employee("abinash",5000.00,"dev"),new Employee("kanha",65000.00,"dev"),new Employee("dinesh",45000.00,"hr"),new Employee("raj",15000.00,"dev"));
		List<Employee> top3 =
		        list.stream()
		        .sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
		        .limit(3)
		        .collect(Collectors.toList());
		for(Employee i:top3) {
			System.out.println(i.salary);
		}


	}

}
