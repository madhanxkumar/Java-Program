
class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Sent: " + message);
    }
}

class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Sent: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class NotificationManagementSystem {

    static void send(Notification n) {
        n.sendNotification("Hello Employee!");
    }

    public static void main(String[] args) {

        Notification n;

        n = new EmailNotification();
        send(n);

        n = new SMSNotification();
        send(n);

        n = new PushNotification();
        send(n);
    }
}
