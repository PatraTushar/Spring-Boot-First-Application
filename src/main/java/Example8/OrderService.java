package Example8;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class OrderService {


    @Autowired
    @Qualifier("whatsAppNotification")
    private NotificationService notificationService;

    public OrderService() {

        System.out.println("Order Service Object is created ");
    }


//    public OrderService( @Qualifier("emailNotification") EmailNotification emailNotification) {
//
//        this.notificationService = emailNotification;
//    }


//    @Qualifier("SMSNotification")
//    public void setNotificationService(NotificationService notificationService) {
//        this.notificationService = notificationService;
//    }

    public void orderInfo() {

        System.out.println(" order placed successfully ");
        notificationService.sendNotification("Hello I Am Learning Spring Boot ");
    }


}
