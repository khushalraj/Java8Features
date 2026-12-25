package com.example.features;

import java.util.function.Consumer;

public class MethodRefMain {
	public static void main(String[] args) {
		Consumer<String> s = Demo::display;
		s.accept("Khushal");
	}
}
