package com.nit.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindTheSumOfEvenNumbersInList {

	public static void main(String[] args) {
		
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
		
		Optional<Integer> sum = list.stream().filter(ele -> ele % 2 == 0).reduce((a, b) -> a + b);
		System.out.println(sum.get());

		Integer totalSum = list.stream().filter(ele -> ele % 2 == 0).reduce(10, (a, b) -> a + b);
		System.out.println(totalSum);
	}
}
