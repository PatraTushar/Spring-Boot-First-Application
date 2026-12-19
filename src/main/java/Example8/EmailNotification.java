package Example8;

import org.springframework.stereotype.Component;

@Component
public class EmailNotification implements NotificationService {

    @Override
    public void sendNotification(String message) {

        System.out.println(" Email Sent " + message);
    }
}
