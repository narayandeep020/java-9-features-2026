package com.gfg;

import java.util.Map;

public class OfEntriesMethod {

	public static void main(String[] args) {

		Map<String, Integer> ages = Map.ofEntries(
				Map.entry("Deep", 25), Map.entry("Satya", 19),
				Map.entry("Devendra", 35), 
				Map.entry("Shivam", 29)
				);

		System.out.println("Name With Age:");
		System.out.println(ages);
	}

}
