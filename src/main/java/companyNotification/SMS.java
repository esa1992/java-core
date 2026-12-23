package companyNotification;

public class SMS extends Notification implements NotificationInterface {

    @Override
    public void send(String message) {
        System.out.println("СМС: " + message);
    }
}
