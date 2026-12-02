package com.nit.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Find_the_average_salary_department_wise {

	public static void main(String[] args) {
		List<Employee> empList = List.of(new Employee("Naveen", 60000d, "HR"), new Employee("ABC", 50000d, "HR"),
				new Employee("Shankar", 60000d, "IT"), new Employee("Pushpa", 70000d, "IT"));
		Map<String,Double> result = empList.stream().collect(Collectors.groupingBy(Employee::getEdepartment,Collectors.averagingDouble(Employee::getSalary)));
		System.out.println(result);
	}

}
