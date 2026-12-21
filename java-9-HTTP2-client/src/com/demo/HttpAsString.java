package com.demo;

import java.net.URI;

import jdk.incubator.http.HttpClient;
import jdk.incubator.http.HttpRequest;
import jdk.incubator.http.HttpResponse;

public class HttpAsString {
	public static void main(String[] args) {

		try {
			// Create HTTP Client
			HttpClient httpClient = HttpClient.newHttpClient();

			// Create HTTP Request
			HttpRequest httpRequest = HttpRequest.newBuilder().uri(new URI("https://www.firefox.com/")).GET().build();

			// Synchronous send() method
			// HttpResponse.BodyHandler.asString() handles
			// the body of the response as a String.
			HttpResponse<String> httpResponse = httpClient.send(httpRequest, HttpResponse.BodyHandler.asString());

			// statusCode() returns the status code
			System.out.println("Status of operation performed:" + httpResponse.statusCode() + "\n" + "Header Request: "
					+ httpResponse.headers());

		} catch (Exception e) {
			System.out.println("Exception: " + e);
		}
	}
}
