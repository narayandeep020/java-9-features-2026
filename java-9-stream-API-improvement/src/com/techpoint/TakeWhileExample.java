package com.techpoint;

import java.util.List;
import java.util.stream.Collectors;

public class TakeWhileExample {

	public static void main(String[] args) {

		List<Integer> list = List.of(2, 2, 4, 3, 5, 6, 7, 8, 9);

		// takeWhile() example
		list = list.stream().takeWhile(n -> n % 2 == 0).collect(Collectors.toList());
		System.out.println("takeWhile: " + list);
	}

}
