package com.nit.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindTheSumOfAllNumbersInTheList {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1,2,3,4,5);
		Optional<Integer> count = list.stream().reduce((a,b)->a+b);
		System.out.println(count.get());
		
		Integer sum = list.stream().reduce(10,(a,b)->a+b);
		System.out.println(sum);
	}
}
