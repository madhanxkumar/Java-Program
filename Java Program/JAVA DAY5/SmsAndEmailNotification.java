class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        super(e.recipient, e.message);
        subject = e.subject;
        attachment = e.attachment;
    }

    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {
        super(recipient, message);
        phoneNumber = phone;
        characterLimit = limit;
    }

    SMSNotification(SMSNotification s) {
        super(s.recipient, s.message);
        phoneNumber = s.phoneNumber;
        characterLimit = s.characterLimit;
    }

    void send() {
        System.out.println("\nSMS NOTIFICATION");

        String sms = message;

        if (sms.length() > characterLimit) {
            sms = sms.substring(0, characterLimit);
        }

        System.out.println("Recipient: " + recipient);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Message: " + sms);
    }
}

class PushNotification extends Notification {
    String deviceID;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceID, String priority) {
        super(recipient, message);
        this.deviceID = deviceID;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        super(p.recipient, p.message);
        deviceID = p.deviceID;
        priority = p.priority;
    }

    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

public class SmsAndEmailNotification {
    public static void main(String[] args) {

        EmailNotification e = new EmailNotification(
            "Madhan", "Your order has been shipped",
            "Order Update", true
        );

        SMSNotification s = new SMSNotification(
            "Madhan",
            "Your order has been shipped successfully",
            "9876543210", 20
        );

        PushNotification p = new PushNotification(
            "Madhan", "Your order has been shipped",
            "DEVICE101", "High"
        );

        e.send();
        s.send();
        p.send();

        System.out.println("\nCOPY NOTIFICATIONS");

        EmailNotification e2 = new EmailNotification(e);
        SMSNotification s2 = new SMSNotification(s);
        PushNotification p2 = new PushNotification(p);

        e2.send();
        s2.send();
        p2.send();
    }
}
