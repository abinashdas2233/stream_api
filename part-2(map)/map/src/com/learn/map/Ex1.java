package com.learn.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class Ex1 {

	public static void main(String[] args) {
		/* write a program to convert a group of lowercase string into uppercase 
		& stored into another collection*/
		List<String>list=Arrays.asList("cat","bat","bike","cycle","duke");
		List<String>upperCase=new ArrayList<>();
		
		upperCase=list.stream().map((i)->i.toUpperCase()).collect(Collectors.toList());
		System.out.print(upperCase);
		
		

	}

}
