package service;

import model.Notification;

public class NotificationEmail implements Notification {
	@Override
	public void send(String message) {
		System.out.println("Sending Email: " + message);
	}
}
