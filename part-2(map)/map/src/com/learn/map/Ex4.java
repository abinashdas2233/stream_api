package com.learn.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
class Employee{
	int id;
	String name;
	double salary;
	public Employee(int id,String name,double salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
}

public class Ex4 {

	public static void main(String[] args) {
		/*create an Employee object having an attribute id,name,salary.
		 * store salary of each employee into anoter list whose salary >2000 */
		
		List<Employee>list=Arrays.asList(
				new Employee(1,"abhi",2000.00),
				new Employee(2,"kanha",1400.00),
				new Employee(3,"dinesh",5000.00),
				new Employee(4,"kartik",6000.00),
				new Employee(5,"surya",8000.00));
		
		List<Double>salaries=new ArrayList<>();
		
		salaries=list.stream().filter((i)->i.salary>2000).map(e->e.salary).collect(Collectors.toList());
		System.out.println(salaries);

	}

}
