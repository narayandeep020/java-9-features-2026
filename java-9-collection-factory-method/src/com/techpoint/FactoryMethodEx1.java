package com.techpoint;

import java.util.ArrayList;
import java.util.List;

// Before java 9 factory methods

public class FactoryMethodEx1 {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Java");
		list.add("JavaFX");
		list.add("Spring");
		list.add("Hibernate");
		list.add("JSP");

		for (String s : list) {
			System.out.println(s);
		}
	}
}
