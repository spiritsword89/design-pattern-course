package com.topedu.Memento;

public class MementoClient {
    public static void main(String[] args) {
        Caretaker caretaker = new Caretaker();

        Hero hero = new Hero("mm12345", 100, 100, 80, 1900, caretaker);

        // Backup the str and def before challenging the boss
        hero.backup();

        // When the hero is defeated by the boss, penalty applies.
        hero.penalty(80, 80);

        System.out.println(hero);

        // we can recover the state to the hero
        hero.recover();

        System.out.println(hero);
    }
}
