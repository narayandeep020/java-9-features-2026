package com.techpoint;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DropWhileExample {

	public static void main(String[] args) {

		// dropWhile() example
		List<Integer> list = Stream.of(2, 2, 4, 3, 5, 6, 7, 8, 9).dropWhile(n -> n % 2 == 0)
				.collect(Collectors.toList());

		System.out.println("dropWhile: " + list);
	}

}
