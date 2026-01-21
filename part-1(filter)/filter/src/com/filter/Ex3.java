package com.filter;

import java.util.Arrays;
import java.util.List;

public class Ex3 {

	public static void main(String[] args) {
		// from a group of string list,print only those string whose length >6 & <8.
		List<String>list=Arrays.asList("abinash-das","abhi","aswinma","nikhill","zomato");
		list.stream().filter((i)->i.length()>6 && i.length()<8).forEach((i)->System.out.print(i+"->"));
		
		

	}

}
