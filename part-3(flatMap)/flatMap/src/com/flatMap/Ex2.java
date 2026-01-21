package com.flatMap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Ex2 {
	//write a programme to store a multiple collection data into a single collection

	public static void main(String[] args) {
		List<String>team1=Arrays.asList("abhi","ram","shyam");
		List<String>team2=Arrays.asList("july","dinesh","kartik");
		List<String>team3=Arrays.asList("abhinash","anil","divya");
		
		List<List<String>>multi=new ArrayList<List<String>>();
		multi.add(team1);
		multi.add(team2);
		multi.add(team3);
		//Before java8 normal process to retrive
		/*for(List<String>teams:multi) {
			for(String person:teams) {
				System.out.println(person);
			}
		}*/
		
		//In java8 using stream api
		List<String> result=multi.stream().flatMap(i->i.stream()).collect(Collectors.toList());
		System.out.println(result);


	}

}
