package com.topedu.Command;

public class CommandOn implements Command {

    private Receiver receiver;

    public CommandOn(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.on();
    }

    @Override
    public int getComponentIndex() {
        return receiver.getIndex();
    }
}
