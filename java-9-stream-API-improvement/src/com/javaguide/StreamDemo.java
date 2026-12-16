package com.javaguide;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo {

	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<>();
		l1.add(2);
		l1.add(4);
		l1.add(1);
		l1.add(6);
		l1.add(5);
		l1.add(8);
		System.out.println("Initial List: " + l1);

		List<Integer> l2 = l1.stream().filter(x -> x % 2 == 0).collect(Collectors.toList());
		System.out.println("After filter(): " + l2);

		List<Integer> l3 = l1.stream().takeWhile(x -> x % 2 == 0).collect(Collectors.toList());
		System.out.println("After takeWhile(): " + l3);
	}
}
