package Main;

import factory.NotificationFactory;
import model.Notification;

public class Main {
    public static void main(String[] args) {

        Notification notification = NotificationFactory.createNotification("email");
        notification.send("whats up homie, where are you been?");

        Notification other = NotificationFactory.createNotification("whatsapp");
        other.send("Message by WhatsApp");
        
        Notification wom = NotificationFactory.createNotification("sms");
        wom.send("Pasate a wom con este link https//:linksospechoso.com");
    }
}