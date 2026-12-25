package com.example.features;

import java.util.function.Function;

public class ConstructorRefMain {
public static void main(String[] args) {
	Function<String,Emp> r =  Emp::new;
	        Emp emp = r.apply("Khushal");
	        System.out.println(emp.name);
	
     
}
}
