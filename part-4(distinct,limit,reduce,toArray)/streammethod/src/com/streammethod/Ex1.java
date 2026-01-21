package com.streammethod;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex1 {

	public static void main(String[] args) {
		//Demonstrating the use of distince,count,limit
		List<String>list=Arrays.asList("bus","bus","car","toy","apple","toy");
		//distinct
		List<String>distinctElements=list.stream().distinct().collect(Collectors.toList());
		System.out.println(distinctElements);
		
		//count
		long count=list.stream().count();
		System.out.println(count);
		
		//limit
		list.stream().limit(2).forEach(i->System.out.println(i));
		
	}

}
