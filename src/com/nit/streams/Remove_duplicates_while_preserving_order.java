package com.nit.streams;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Remove_duplicates_while_preserving_order {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(4, 2, 7, 2, 4, 9, 7, 1);
		
		numbers.stream().distinct().forEach(System.out::print);
		System.out.println();
		numbers.stream().collect(Collectors.toCollection(LinkedHashSet::new)).forEach(System.out::print);
	}
}
