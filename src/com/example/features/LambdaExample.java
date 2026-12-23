package com.example.features;

public class LambdaExample {
public static void main(String[] args) {
	Runnable r = () -> System.out.println("Hello");
	r.run();	
}
}
