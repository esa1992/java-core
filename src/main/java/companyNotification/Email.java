package companyNotification;

public class Email extends Notification implements NotificationInterface {

    @Override
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}
