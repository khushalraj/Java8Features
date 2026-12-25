package com.example.features;

import java.util.StringJoiner;

public class StringJoinerMain {
public static void main(String[] args) {
	StringJoiner s = new StringJoiner(",", "[" , "]");
	s.add("Java");
	s.add("SpringBoot");
	s.add("AI");
	System.out.println(s);
}
}
