package com.techpoint;

import java.util.stream.Stream;

public class NullableExample {

	public static void main(String[] args) {

		// ofNullable() example
		Stream<Integer> val = Stream.ofNullable(null);
		val.forEach(System.out::println);

	}
}
