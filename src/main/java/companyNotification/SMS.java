package companyNotification;

public class SMS implements NotificationInterface {

    @Override
    public void send(String message) {
        System.out.println("СМС: " + message);
    }
}
