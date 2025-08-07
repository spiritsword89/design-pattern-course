package com.topedu.Command;

public class CommandClient {

    public static void main(String[] args) {
        Remote remote = new Remote();
        TV tv = new TV();
        CommandOn tvCommandOn = new CommandOn(tv);
        CommandOff tvCommandOff = new CommandOff(tv);
        remote.setComponent(tvCommandOn, tvCommandOff);

        SoundSystem soundSystem = new SoundSystem();
        CommandOn soundCommandOn = new CommandOn(soundSystem);
        CommandOff soundCommandOff = new CommandOff(soundSystem);
        remote.setComponent(soundCommandOn, soundCommandOff);

        Light light = new Light();
        CommandOn lightCommandOn = new CommandOn(light);
        CommandOff lightCommandOff = new CommandOff(light);
        remote.setComponent(lightCommandOn, lightCommandOff);

        AirCon airCon = new AirCon();
        CommandOn airConCommandOn = new CommandOn(airCon);
        CommandOff airConCommandOff = new CommandOff(airCon);
        remote.setComponent(airConCommandOn, airConCommandOff);

        MicroWave microWave = new MicroWave();
        CommandOn mwcommandOn = new CommandOn(microWave);
        CommandOff mwcommandOff = new CommandOff(microWave);
        remote.setComponent(mwcommandOn, mwcommandOff);

        remote.pressOnButton(4);
        remote.pressUndo();
    }
}
