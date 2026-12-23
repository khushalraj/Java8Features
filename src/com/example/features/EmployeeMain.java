package com.example.features;

import java.util.ArrayList;
import java.util.List;

public class EmployeeMain {
	public static void main(String[] args) {
		List<Employee> empList = new ArrayList<Employee>();
		empList.add(new Employee(1, "Khushal", 50000));
		empList.add(new Employee(2, "Abhay", 40000));
		empList.add(new Employee(3, "Naveen", 600000));
		empList.sort((e1, e2) -> Double.compare(e1.salary, e2.salary));
		empList.forEach(e1->{
			System.out.println(e1);
		});

	}
}
