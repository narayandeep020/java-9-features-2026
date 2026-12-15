package com.gfg;

import java.util.Map;

public class FactoryMethodInMap {

	public static void main(String[] args) {

		Map<Integer, String> kvInMap = Map.of(101, "Java", 102, "Kotlin", 103, "Groovy");

		System.out.println(kvInMap);
	}

}
