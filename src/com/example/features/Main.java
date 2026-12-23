package com.example.features;

public class Main {
public static void main(String[] args) {
	AdditionOfTwoNumbers add = (a,b)->{
		return a+b;
	};
	System.out.println("addition of two numbers : "+add.add(10, 20));
}
}
