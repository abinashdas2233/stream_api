package com.filter;


import java.util.Arrays;
import java.util.List;

public class Ex4 {
		//write  a program to  find a group Strings from a collection excluding null
	public static void main(String[] args) {
		List<String>list=Arrays.asList("Abinash","Aswin",null,"kanha","ruhi");
		
		list.stream().filter((i)->i!=null).forEach((i)->System.out.print(i+" ->"));

	}

}
