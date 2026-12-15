package com.techpoint;

import java.util.ArrayList;
import java.util.List;

public class SafeVarNotUse {

//	@SuppressWarnings("unchecked")
	public void display(List<String>... products) {
		for (List<String> product : products) {
			System.out.println(product);
		}
	}

	public static void main(String[] args) {
		SafeVarNotUse p = new SafeVarNotUse();
		List<String> list = new ArrayList<String>();
		list.add("Laptop");
		list.add("Tablet");
		p.display(list);

	}
}
