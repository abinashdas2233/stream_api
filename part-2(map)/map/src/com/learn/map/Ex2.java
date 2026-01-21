package com.learn.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex2 {

	public static void main(String[] args) {
		// write a program to check length of group of strings and add it into another collection
		
		List<String>list=Arrays.asList("cat","bat","bike","cycle","duke");
		List<Integer>lengthsWord=new ArrayList<>();
		lengthsWord=list.stream().map((i)->i.length()).collect(Collectors.toList());
		
		System.out.print(lengthsWord);
		
	}

}
