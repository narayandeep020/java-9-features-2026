package com.demo;

import java.net.URI;
import java.nio.file.Path;
import java.nio.file.Paths;

import jdk.incubator.http.HttpClient;
import jdk.incubator.http.HttpRequest;
import jdk.incubator.http.HttpResponse;

public class HttpAsPath {

	public static void main(String[] args) {

		try {
			// Create a HttpClient
			HttpClient httpClient = HttpClient.newHttpClient();

			// create a HttpRequest object with the URL
			HttpRequest httpRequest = HttpRequest.newBuilder().uri(new URI("https://www.firefox.com/"))
					.GET()
					.build();

			HttpResponse<Path> httpResponse = httpClient.send(httpRequest,
					HttpResponse.BodyHandler.asFile(Paths.get("FireFox.html")));

			System.out.println("Status of operation performed: " + httpResponse.statusCode());

			System.out.println("Response body: " + httpResponse.body());
			
		} catch (Exception e) {
			System.out.println("Exception: " + e);
		}
	}

}
