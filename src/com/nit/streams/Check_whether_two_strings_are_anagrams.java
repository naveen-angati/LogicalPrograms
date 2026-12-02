package com.nit.streams;

public class Check_whether_two_strings_are_anagrams {

	public static void main(String[] args) {

		String str1 = "listen";
		String str2 = "silent";

		Boolean result = str1.length() == str2.length()
				&& str1.chars().sorted().boxed().toList().equals(str2.chars().sorted().boxed().toList());
		System.out.println(result);
		
		Boolean result2 = str1.length() == str2.length()
				&& str1.chars().mapToObj(ch->ch).sorted().toList().equals(str2.chars().sorted().mapToObj(ch->ch).toList());
		System.out.println(result2);

	}
}
