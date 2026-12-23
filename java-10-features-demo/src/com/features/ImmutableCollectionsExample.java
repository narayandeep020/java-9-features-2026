package com.features;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class ImmutableCollectionsExample {

	public static void main(String[] args) {

		List<String> list = List.of("A", "B", "C", "D");
		List<String> immutableList = List.copyOf(list);

		Set<String> set = Set.of("W", "X", "Y", "Z");
		Set<String> immutableSet = Set.copyOf(set);

		Map<String, Integer> map = Map.of("Deep", 1, "Deva", 2, "Satya", 3);
		Map<String, Integer> immutableMap = Map.copyOf(map);

		System.out.println("Immutable List: " + immutableList);
		System.out.println("Immutable Set: " + immutableSet);
		System.out.println("Immutable Map: " + immutableMap);
	}
}
