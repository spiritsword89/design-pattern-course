package com.topedu.Command;

public class Remote {

    private Command[] commandOns = new Command[5];
    private Command[] commandOffs = new Command[5];
    private Command undoCommand;

    public void setComponent(CommandOn commandOn, CommandOff commandOff) {
        commandOns[commandOn.getComponentIndex()] = commandOn;
        commandOffs[commandOff.getComponentIndex()] = commandOff;
    }

    public void pressOnButton(int index) {
        commandOns[index].execute();
        undoCommand = commandOffs[index];
    }

    public void pressOffButton(int index) {
        commandOffs[index].execute();
        undoCommand = commandOns[index];
    }

    public void pressUndo() {
        System.out.println("===============Undo Action==============");
        undoCommand.execute();
    }
}
