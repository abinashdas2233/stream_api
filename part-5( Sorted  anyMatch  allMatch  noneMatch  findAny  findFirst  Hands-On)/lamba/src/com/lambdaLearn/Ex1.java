package com.lambdaLearn;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Ex1 {

	public static void main(String[] args) {
		// sorted()in asscending order
		List<Integer>list=Arrays.asList(2,4,3,1,5,7,4,8,9,6);
		List<Integer>ascendingOrder=list.stream().sorted().collect(Collectors.toList());
		System.out.println(ascendingOrder);
		
		
		//sorted()in descendingOrder
		List<Integer>descendingOrder=list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(descendingOrder);
		

	}

}
