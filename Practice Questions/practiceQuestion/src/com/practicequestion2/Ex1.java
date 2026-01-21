package com.practicequestion2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex1 {

	public static void main(String[] args) {
		// Find duplicate elements in a list.
		List<Integer> list = Arrays.asList(1,2,3,2,4,5,3);
		list.stream().collect(Collectors.groupingBy(n->n,Collectors.counting()))
		.entrySet().stream().filter((i)->i.getValue()>1).forEach((i)->System.out.println(i.getKey()));

		
	}

}
