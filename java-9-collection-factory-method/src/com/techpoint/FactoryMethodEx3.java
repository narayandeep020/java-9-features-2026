package com.techpoint;

import java.util.Set;

// Java 9 Set Interface

public class FactoryMethodEx3 {

	public static void main(String[] args) {

		Set<String> set = Set.of("Java", "JavaFX", "Spring", "Hibernate", "JSP");

		for (String s1 : set) {
			System.out.println(s1);
		}
	}

}
