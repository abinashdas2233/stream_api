package com.flatMap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Student{
	int id;
	String name;
	String course;
	public Student(int id, String name, String course) {
		super();
		this.id = id;
		this.name = name;
		this.course = course;
	}
	
}

public class Ex3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Student>sl1=Arrays.asList(new Student(1,"kanha","java"),new Student(2,"rabi","python"),new Student(3,"shyam","fullstack"));
		List<Student>sl2=Arrays.asList(new Student(11,"binesh","java"),new Student(12,"dinesh","python"),new Student(13,"yam","fullstack"));
		List<Student>sl3=Arrays.asList(new Student(21,"kanha","java"),new Student(22,"rabi","python"),new Student(23,"nitesh","fullstack"));
		
		List<List<Student>>finalList=Arrays.asList(sl1,sl2,sl3);
		
		List<Student>resultList=finalList.stream().flatMap((i)->i.stream()).collect(Collectors.toList());
		resultList.forEach((i)->System.out.println("id-"+i.id+" name-"+i.name+" course-"+i.course));
		

	}

}
