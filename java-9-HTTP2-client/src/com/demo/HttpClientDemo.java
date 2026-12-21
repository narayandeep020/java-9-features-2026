package com.demo;

import java.net.URI;

import jdk.incubator.http.HttpClient;
import jdk.incubator.http.HttpRequest;
import jdk.incubator.http.HttpResponse;

public class HttpClientDemo {

	public static void main(String[] args) {

		try {
			// Create HTTP Client
			HttpClient httpclient = HttpClient.newBuilder()
					.version(HttpClient.Version.HTTP_2)
					.build();

			// Create HTTP Request
			HttpRequest httprequest = HttpRequest.newBuilder()
					.uri(new URI("https://www.google.com"))
					.GET()
					.build();

			// Send Request
			HttpResponse<String> response = httpclient.send(httprequest, HttpResponse.BodyHandler.asString());

			// Display Response
			System.out.println("Status Code: " + response.statusCode());
			System.out.println("HTTP Version: " + response.version());
			System.out.println("Final Request: " + response.finalRequest());
//			System.out.println("Response Body: " + response.body());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
