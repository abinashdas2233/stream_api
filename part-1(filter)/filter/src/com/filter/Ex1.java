package com.filter;
import java.util.*;
import java.util.stream.Collectors;

public class Ex1 {

	public static void main(String[] args) {
		//finding even number from stream
		
		/*Approach-1 to add number in a list
		List<Integer>list=new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);*/
		
		//Approach-2 to add number in a list
		List<Integer>list=Arrays.asList(1,2,3,4,5);
		List<Integer>evenList=new ArrayList<>();
		
		evenList=list.stream().filter((i)->i%2==0).collect(Collectors.toList());
		System.out.println(evenList);
		
		
		
		

	}

}
