package Example8;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MainApp {

    public static void main(String[] args) {

        ApplicationContext container = SpringApplication.run(MainApp.class);
        OrderService orderService = (OrderService) container.getBean("orderService");
        orderService.orderInfo();


    }
}
