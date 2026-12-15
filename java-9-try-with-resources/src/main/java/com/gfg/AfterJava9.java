package com.gfg;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class AfterJava9 {

	public static void main(String[] args) throws IOException {

		File file = new File("E:\\application_secret\\abc.txt");

		BufferedReader br = new BufferedReader(new FileReader(file));

		try (br) {
			String st = br.readLine();
			System.out.println(st);
		}
	}

}
