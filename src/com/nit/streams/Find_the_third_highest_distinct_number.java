package com.nit.streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Find_the_third_highest_distinct_number {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(10, 20, 30, 40, 40, 50, 50);
		Integer result = list.stream().distinct().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElseThrow(()->new RuntimeException("Third-highest number not found"));
		System.out.println(result);
	}

}
