package com.flatMap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex1 {

	public static void main(String[] args) {
		/* write a programme to store all element from multiple collection
		 * to single collection using stream */
		
		List<Integer>list1=Arrays.asList(1,2);
		List<Integer>list2=Arrays.asList(3,4);
		List<Integer>list3=Arrays.asList(5,6);
		
		List<List<Integer>>finalList=Arrays.asList(list1,list2,list3);
		
		List<Integer>result=finalList.stream().flatMap(i->i.stream()).collect(Collectors.toList());
		System.out.println(result); 
	}

}
