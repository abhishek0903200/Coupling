import loose.EmailNotificationService;
import loose.NotificationService;
import loose.SMSNotificationService;
import tight.UserService;

public class AppMain {
    public static void main(String[] args) {

        // Tight
        UserService userService = new UserService();
        userService.notifyUser("Order placed");

        // Loose
        NotificationService emailService = new EmailNotificationService();
        NotificationService smsService = new SMSNotificationService();
        loose.UserService userServiceLoose = new loose.UserService(emailService);
        loose.UserService emailServiceLoose = new loose.UserService(smsService);
        userServiceLoose.notifyUser("Order Processed");
        emailServiceLoose.notifyUser("email");
        /*
        Constructor Injection - dependency is injected by constructor
        setter injection - dependency is injected via setter method
        Field Injection - dependency is assigned directly to a field
        */

        // setter injection
        loose.UserService userServiceLooseSetter =
                new loose.UserService();
        userServiceLooseSetter.setNotificationService(emailService);
        // feild injection
        userServiceLooseSetter.notificationService = smsService;
    }
}
