package companyNotification;

public class PUSH implements NotificationInterface {

    @Override
    public void send(String message) {
        System.out.println("PUSH: " + message);
    }
}
