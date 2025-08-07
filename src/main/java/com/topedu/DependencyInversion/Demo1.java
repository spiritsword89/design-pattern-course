package com.topedu.DependencyInversion;

/**
 *  This demo violated dependency inversion principle
 *  This is because the person instance could receive many other types of messages in addition to email and phone text.
 *  Whenever this is a new message type for the person, we have to add new codes in the Person.class
 */
public class Demo1 {
    public static void main(String[] args) {
        Person person = new Person();
        Email email = new Email();
        PhoneText phoneText = new PhoneText();

        person.receiveMessage(email);
        person.receiveMessage(phoneText);
    }
}

class Email {
    public String getMessage() {
        return "Email Message";
    }
}

class PhoneText {
    public String getMessage() {
        return "Phone Message";
    }
}

class InstagramMesssage {

}

class WhatsappMessage {

}

class Person {
    public void receiveMessage(Email email) {
        System.out.println(email.getMessage());
    }

    public void receiveMessage(PhoneText phoneText) {
        System.out.println(phoneText.getMessage());
    }
}



// Detail class
class BookingController {
    // depend on BookingService
    private BookingService bookingService;
    // private BookingServiceImpl bookingServiceImpl

}

interface BookingService {

}

class BookingServiceImpl implements BookingService {

}