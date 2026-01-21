package com.practicequestion2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex8 {

	public static void main(String[] args) {
		// Average salary per department
		List<Employee>list=Arrays.asList(new Employee("abinash",5000.00,"dev"),new Employee("kanha",65000.00,"dev"),new Employee("dinesh",45000.00,"hr"),new Employee("raj",15000.00,"dev"));
		list.stream().collect(Collectors.groupingBy(n->n.dept,Collectors.averagingDouble(e->e.salary))).forEach((dept,salary)->System.out.println(dept+" "+salary));

	}

}
