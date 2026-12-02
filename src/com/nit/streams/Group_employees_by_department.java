package com.nit.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Group_employees_by_department {

	public static void main(String[] args) {
		List<Employee> empList = List.of(new Employee("Naveen", 50000d, "HR"), new Employee("ABC", 60000d, "HR"),
				new Employee("Shankar", 60000d, "IT"), new Employee("Pushpa", 40000d, "IT"),
				new Employee("Jhon", 90000d, "QA"), new Employee("Sushma", 40000d, "QA"));
		Map<String,List<Employee>> finalResult = empList.stream().collect(Collectors.groupingBy(Employee::getEdepartment));
		finalResult.forEach((key,value)->System.out.println(finalResult.get(key)));
	}
}
