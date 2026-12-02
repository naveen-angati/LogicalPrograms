package com.nit.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Find_the_second_highest_salary_department_wise {

	
	public static void main(String[] args) {
		List<Employee> empList = List.of(
			    new Employee("Naveen", 50000d, "HR"),
			    new Employee("ABC", 70000d, "HR"),
			    new Employee("Ravi", 90000d, "HR"),
			    new Employee("Shankar", 60000d, "IT"),
			    new Employee("Pushpa", 40000d, "IT"),
			    new Employee("Kiran", 80000d, "IT"),
			    new Employee("Priya", 30000d, "Finance"),
			    new Employee("Arun", 50000d, "Finance")
			);
		
		empList.stream();
	}
}
