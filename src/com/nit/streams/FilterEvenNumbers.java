package com.nit.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterEvenNumbers {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(7, 8, 3, 7, 9, 3, 2, 6);
		List<Integer> evenNumList = list.stream().filter(e -> e % 2 == 0).collect(Collectors.toList());
		System.out.println(evenNumList);
	}
}
