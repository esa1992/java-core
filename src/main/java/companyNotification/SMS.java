package companyNotification;

public class SMS extends Notification {
    @Override
    public void senText (String message) {
        System.out.println("SMS: " + message);
    }
}
