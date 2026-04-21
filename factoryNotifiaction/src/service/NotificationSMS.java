package service;

import model.Notification;

public class NotificationSMS implements Notification {
	@Override
	public void send(String message) {
		System.out.println("Sending SMS: " + message);
	}

}
