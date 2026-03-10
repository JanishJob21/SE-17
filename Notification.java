package app;

// Abstract class
abstract class Notification1 {

    // Abstract method
    abstract void sound();
}

// Email notification class
class Email extends Notification1 {
    @Override
    void sound() {
        System.out.println("Email notification sound");
    }
}

// SMS notification class
class SMS extends Notification1 {
    @Override
    void sound() {
        System.out.println("SMS notification sound");
    }
}

// Main class
public class Notification {

    public static void main(String[] args) {

        Notification1 n1 = new Email();
        n1.sound();

        Notification1 n2 = new SMS();
        n2.sound();
    }
}
