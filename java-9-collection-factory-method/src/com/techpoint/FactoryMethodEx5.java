package com.techpoint;

import java.util.Map;

// Java 9 Map Interface ofEntries() Method Example

public class FactoryMethodEx5 {

	public static void main(String[] args) {

		Map.Entry<Integer, String> m1 = Map.entry(101, "Java");
		Map.Entry<Integer, String> m2 = Map.entry(102, "JavaFX");
		Map.Entry<Integer, String> m3 = Map.entry(103, "Spring");

		Map<Integer, String> map = Map.ofEntries(m1, m2, m3);

		for (Map.Entry<Integer, String> m : map.entrySet()) {
			System.out.println(m.getKey() + "  " + m.getValue());
		}

	}
}
