package com.techpoint;

import java.util.stream.Stream;

public class IterateExample {

	public static void main(String[] args) {

		// iterate() example

//		Stream.iterate(1, i -> i <= 10, i -> i * 3).forEach(System.out::println);

		Stream<Integer> num = Stream.iterate(1, i -> i <= 10, i -> i * 2);
		num.forEach(System.out::println);
	}

}
