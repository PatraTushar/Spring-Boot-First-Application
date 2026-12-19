package Example8;

import org.springframework.stereotype.Component;

@Component
public class SMSNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {

        System.out.println(" SMS sent " + message);
    }
}
