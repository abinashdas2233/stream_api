package com.practicequestion2;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Ex3 {

	public static void main(String[] args) {
		// Count frequency of each element
		List<String> list = Arrays.asList("a","b","a","c");
		list.stream().collect(Collectors.groupingBy(n->n,LinkedHashMap :: new,Collectors.counting()))
		.entrySet().forEach((i)->System.out.println(i));
		

	}

}
