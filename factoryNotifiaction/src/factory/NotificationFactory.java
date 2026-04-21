package factory;

import model.Notification;
import service.NotificationEmail;
import service.NotificationSMS;
import service.NotificationWhatsapp;

public class NotificationFactory {
	
	public static Notification createNotification(String tipo) {
		if (tipo.toLowerCase() == "email") {
			return new NotificationEmail();
		}
		else if (tipo.toLowerCase() == "sms") {
			return new NotificationSMS();
		}
		else if (tipo.toLowerCase() == "whatsapp") {
			return new NotificationWhatsapp();
		}
		else {
			throw new IllegalArgumentException("no supported Type of notificacion");
		}
	}
}
