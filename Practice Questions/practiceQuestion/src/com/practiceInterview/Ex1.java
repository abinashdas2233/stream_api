package com.practiceInterview;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex1 {
	//1.Find duplicate elements in a list.

	public static void main(String[] args) {
		List<Integer>list=Arrays.asList(11,22,44,11,23,22);
		
		list.stream().collect(Collectors.groupingBy(n->n,Collectors.counting())).entrySet().stream().filter((i)->i.getValue()>1).forEach((i)->System.out.println(i.getKey()));

	}

}
