package com.nit.streams;

import java.util.Comparator;
import java.util.List;

public class Find_the_maximum_and_minimum_numbers {
	
	public static void main(String[] args) {
		List<Integer> numbers = List.of(12, 45, 7, 89, 23, 3, 56);
		Integer maxNum = numbers.stream().max(Comparator.comparingInt(bo->bo)).orElseGet(null);
		System.out.println(maxNum);
		
		Integer minNum = numbers.stream().min(Comparator.comparingInt(bo->bo)).orElseGet(null);
		System.out.println(minNum);
	}

}
