package com.topedu.DependencyInversion;

public class Demo2 {
    public static void main(String[] args) {
        NewPerson newPerson = new NewPerson();
        newPerson.receive(new NewEmail());
        newPerson.receive(new NewPhoneText());
        newPerson.receive(new NewWhatsappMessage());
    }
}

interface Message {
    String getMessage();
}

class NewEmail implements Message {

    @Override
    public String getMessage() {
        return "Email Message";
    }
}

class NewPhoneText implements Message {

    @Override
    public String getMessage() {
        return "Phone Message";
    }
}

class NewWhatsappMessage implements Message {

    @Override
    public String getMessage() {
        return "Whatsapp Message";
    }
}

class NewPerson {
    public void receive(Message message) {
        System.out.println(message.getMessage());
    }
}