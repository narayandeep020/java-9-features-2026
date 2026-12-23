package com.features;

import java.util.Optional;

public class OptionalExample {

	public static void main(String[] args) {

		Optional<String> optionalValue = Optional.of("Java-10-Feature");

		String value = optionalValue.orElseThrow();
		System.out.println("Value: " + value);

		Optional<String> empty = Optional.empty();

		try {
			empty.orElseThrow();
		} catch (Exception e) {
			System.out.println("Exception: " + e);
		}
	}

}
