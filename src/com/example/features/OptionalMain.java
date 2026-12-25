package com.example.features;

import java.util.Optional;

public class OptionalMain {
public static void main(String[] args) {
	String s = null;
	Optional<String> value = Optional.of(s);
    System.out.println(value.isPresent());
}
}
