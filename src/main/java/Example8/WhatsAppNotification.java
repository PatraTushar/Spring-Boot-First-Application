package Example8;

import org.springframework.stereotype.Component;

@Component
public class WhatsAppNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {

        System.out.println(" WhatsApp Sent " + message);
    }
}
