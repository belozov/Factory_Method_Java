interface Notification {
    public abstract void send(String message);
}
class SMSNotification implements Notification {
        public void send(String message) {
            System.out.println("Отправляется SMS: " + message);
        }
}
class PushNotification implements Notification {
    public void send(String message){
        System.out.println("Отправляется Push: " + message);
    }
}
class EmailNotification implements Notification {
    public void send(String message){
        System.out.println("Отправляется Email: " + message);
    }
}

// Abctract Factory method
abstract class NotificationFactory {
    //Factory Method
    public abstract Notification createNotification();
}

class EmailNotificationFactory extends NotificationFactory {
    public Notification createNotification() {
        return new EmailNotification();
    }
}
class SMSNotificationFactory extends NotificationFactory {
    public Notification createNotification() {
        return new SMSNotification();
    }
}
class PushNotificationFactory extends NotificationFactory {
    public Notification createNotification() {
        return new PushNotification();
    }
}

static class Client {
    private Notification notification;

    public Client(NotificationFactory factory) {
        notification = factory.createNotification();
    }

    public Notification getNotification() {
        return notification;
    }
}

private static void sendNotification(NotificationFactory factory, String message) {
    Client client = new Client(factory);
    client.getNotification().send(message);
}


public void main() {
    sendNotification(new SMSNotificationFactory(), "Привет, Как Дела?");
    sendNotification(new EmailNotificationFactory(), "Вы приняты в Oxford University");
    sendNotification(new PushNotificationFactory(), "Вашу базу атакует ProGamer228");
}


