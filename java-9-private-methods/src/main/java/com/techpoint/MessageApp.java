package com.techpoint;

//Interface Private Method from java 9

interface MessageService {

	default void sendMessage(String message) {
		validateMessage(message);
		System.out.println("Message Sent: " + message);
	}

	default void receiveMessage(String message) {
		validateMessage(message);
		System.out.println("Message received: " + message);
	}

	private void validateMessage(String message) {
		if (message == null || message.isEmpty()) {
			System.out.println("Invalid message");
		} else {
			System.out.println("Message is valid");
		}
	}
}

public class MessageApp implements MessageService {

	public static void main(String[] args) {
		MessageService app = new MessageApp();
		app.sendMessage("Hello Java");
		app.receiveMessage("Welcome to Java-9");
	}
}
