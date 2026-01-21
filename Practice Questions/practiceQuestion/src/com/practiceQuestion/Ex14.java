package com.practiceQuestion;

import java.util.Arrays;
import java.util.List;


class Employee {
	String name;
	Double salary;

	public Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
}

public class Ex14 {

	public static void main(String[] args) {
		// Employees with salary > 30k
		List<Employee>list=Arrays.asList(new Employee("Amit", 40000.00),new Employee("Akash", 4000.00),new Employee("Ahi", 50000.00));
	list.stream().filter((i)->i.salary>30000.00).forEach((i)->System.out.println("name-"+i.name+" salary-"+i.salary));
		

	}

}
