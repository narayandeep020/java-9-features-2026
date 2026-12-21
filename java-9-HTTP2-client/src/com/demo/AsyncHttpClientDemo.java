package com.demo;

import java.net.URI;
import java.net.URISyntaxException;

import jdk.incubator.http.HttpClient;
import jdk.incubator.http.HttpRequest;
import jdk.incubator.http.HttpResponse;

public class AsyncHttpClientDemo {

	public static void main(String[] args) throws URISyntaxException {

		HttpClient client = HttpClient.newHttpClient();

		HttpRequest request = HttpRequest.newBuilder()
				.uri(new URI("https://www.google.com"))
				.GET()
				.build();

		client.sendAsync(request, HttpResponse.BodyHandler.asString())
		.thenApply(HttpResponse::version) // You can apply version <---> statusCode, body, headers, etc.
				.thenAccept(System.out::println)
				.join();
	}
}
