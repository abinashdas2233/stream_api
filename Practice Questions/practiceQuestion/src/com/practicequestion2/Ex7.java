package com.practicequestion2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;



public class Ex7 {

	public static void main(String[] args) {
		// Highest paid employee in each department
		List<Employee>list=Arrays.asList(new Employee("abinash",5000.00,"dev"),new Employee("kanha",65000.00,"dev"),new Employee("dinesh",45000.00,"hr"),new Employee("raj",15000.00,"dev"));
		list.stream().collect(Collectors
				.groupingBy(e->e.dept,Collectors.maxBy(Comparator.comparingDouble(e->e.salary)))).forEach((dept, emp) ->
                System.out.println(dept + " => " + emp.toString())
        );;

	}

}
