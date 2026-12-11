package companyNotification;

public class Email implements NotificationInterface {

    @Override
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}
