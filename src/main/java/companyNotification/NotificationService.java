package companyNotification;

public class NotificationService {

    private final Notification sender;

    public NotificationService(Notification sender) {
        this.sender = sender;
    }

    public void notifyUser(String message) {
        sender.senText(message);
    }
}
