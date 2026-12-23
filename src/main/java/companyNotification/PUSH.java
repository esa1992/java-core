package companyNotification;

public class PUSH extends Notification implements NotificationInterface {

    @Override
    public void send(String message) {
        System.out.println("PUSH: " + message);
    }
}
