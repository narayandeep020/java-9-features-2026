package com.techpoint;

import java.util.List;

//Java 9 List Factory Method Example

public class FactoryMethodEx2 {

	public static void main(String[] args) {

		List<String> list = List.of("Java", "JavaFX", "Spring", "Hibernate", "JSP");

		for (String s : list) {
			System.out.println(s);
		}
	}

}
