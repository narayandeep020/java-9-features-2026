package com.gfg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BeforeFactoryMethod {

	public static void main(String[] args) {
		List<String> language = new ArrayList<>();
		language.add("Java");
		language.add("C++");
		language.add("Python");

		List<String> unmodifyLang = Collections.unmodifiableList(language);

		System.out.println(unmodifyLang);
	}
}
