package com.topedu.Command;

public class CommandOff implements Command {

    private Receiver receiver;

    public CommandOff(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.off();
    }

    @Override
    public int getComponentIndex() {
        return receiver.getIndex();
    }
}
