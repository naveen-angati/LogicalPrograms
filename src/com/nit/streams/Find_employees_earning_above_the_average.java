package com.nit.streams;

import java.util.List;

public class Find_employees_earning_above_the_average {

	public static void main(String[] args) {
		List<Employee> empList = List.of(new Employee("Naveen", 50000d, "HR"), new Employee("ABC", 50000d, "HR"),
				new Employee("Shankar", 60000d, "IT"), new Employee("Pushpa", 40000d, "IT"));
		Double opt = empList.stream().mapToDouble(Employee::getSalary).average().orElse(0);
		empList.stream().filter(emp -> emp.getSalary() > opt).toList().forEach(System.out::println);
	}
}
