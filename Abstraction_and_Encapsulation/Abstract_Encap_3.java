// Create an interface Notification with method send().
// Implement EmailNotification and SMSNotification.

interface Notification{
    void send();
}

class EmailNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Notification sent through the Email");
    }
}

class SMSNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Notification sent through the SMS");
    }
}

public class Abstract_Encap_3 {
    public static void main(String[] args) {
        Notification[] noti = {new EmailNotification(), new SMSNotification()};

        for(Notification n : noti){
            n.send();
        }
    }
}
