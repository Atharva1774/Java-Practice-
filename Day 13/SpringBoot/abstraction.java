interface MessageSender {
    void send(String message);
}
class EmailSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
class SmsSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}
class NotificationService {
    private final MessageSender sender;

    public NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String message) {
        sender.send(message);
    }
}
public class abstraction {
    public static void main(String[] args) {
        MessageSender emailSender = new EmailSender();
        NotificationService emailService =
                new NotificationService(emailSender);

        emailService.notifyUser("Hello! This is an email notification.");
        MessageSender smsSender = new SmsSender();
        NotificationService smsService =
                new NotificationService(smsSender);
        smsService.notifyUser("Hello! This is an SMS notification.");
    }
}