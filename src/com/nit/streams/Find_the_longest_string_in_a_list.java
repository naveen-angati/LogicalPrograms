package com.nit.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Find_the_longest_string_in_a_list {
	
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Naveen","Bhasker","Chandu","Sudha","Pushpa");
		String max = names.stream().max(Comparator.comparingInt(String::length)).orElse("");
		System.out.println(max);
		
		String min = names.stream().min(Comparator.comparingInt(String::length)).orElse("");
		System.out.println(min);
	}

}
