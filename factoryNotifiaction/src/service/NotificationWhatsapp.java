package service;

import model.Notification;

public class NotificationWhatsapp implements Notification {
	@Override
	public void send(String message) {
		System.out.println("Sending Whatsapp: " + message);
	}

}
