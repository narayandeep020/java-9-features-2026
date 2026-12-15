package com.techpoint;

import java.util.Map;

// Java 9 Map Interface Factory Methods

public class FactoryMethodEx4 {

	public static void main(String[] args) {

		Map<Integer, String> map = Map.of(101, "Java", 102, "JavaFX", 103, "Maven", 104, "Hibernate");

		for (Map.Entry<Integer, String> m : map.entrySet()) {
			System.out.println(m.getKey() + "  " + m.getValue());
		}
	}

}
