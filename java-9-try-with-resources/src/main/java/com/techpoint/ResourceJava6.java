package com.techpoint;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ResourceJava6 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = null;
		try {
			br = new BufferedReader(new FileReader("E:\\application_secret\\xyz.txt"));
			String st = br.readLine();
			System.out.println(st);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (br != null) {
				br.close();
			}
		}
	}
}
