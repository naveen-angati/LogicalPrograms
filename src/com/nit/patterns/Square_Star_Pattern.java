package com.nit.patterns;

public class Square_Star_Pattern {

	public static void main(String[] args) {
		print();
	}

	private static void print() {
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 5; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
