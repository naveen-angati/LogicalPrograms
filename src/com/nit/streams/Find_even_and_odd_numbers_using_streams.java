package com.nit.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Find_even_and_odd_numbers_using_streams {

	public static void main(String[] args) {
		List<Integer> numbers = List.of(10, 15, 20, 25, 30, 35, 40, 45);
		Map<Boolean, List<Integer>> result = numbers.stream().collect(Collectors.partitioningBy(num -> num % 2 == 0));
		System.out.println("Even Numbers ::" + result.get(true) + "\nOdd Numbers ::" + result.get(false));
	}
}
