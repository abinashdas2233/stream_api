package com.practicequestion2;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Ex10 {

	public static void main(String[] args) {
		// Word frequency in a sentence
		String str="java is java and java is powerful";
		String[]s=str.split(" ");
		Arrays.stream(s).collect(Collectors.groupingBy((e)->e,Collectors.counting()))
		.entrySet().forEach((e)->System.out.println(e.getKey()+"->"+e.getValue()));
		
	}

}
