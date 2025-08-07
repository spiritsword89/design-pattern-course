package com.topedu.Memento;

public class Hero {
    private String userID;
    private Integer str;
    private Integer def;
    private Integer spd;
    private Integer hp;

    private Caretaker caretaker;

    public Hero(String userID, Integer str, Integer def, Integer spd, Integer hp, Caretaker caretaker) {
        this.userID = userID;
        this.str = str;
        this.def = def;
        this.spd = spd;
        this.hp = hp;
        this.caretaker = caretaker;
    }

    public void backup() {
        Memento memento = new Memento(this.str, this.def);
        caretaker.addMemento(this.userID, memento);
    }

    public void recover() {
        Memento mementoByUserId = caretaker.getMementoByUserId(userID);

        if (mementoByUserId != null) {
            this.str = mementoByUserId.getStr();
            this.def = mementoByUserId.getDef();
        }
    }

    public void penalty(Integer str, Integer def) {
        this.str = str;
        this.def = def;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public Integer getStr() {
        return str;
    }

    public void setStr(Integer str) {
        this.str = str;
    }

    public Integer getDef() {
        return def;
    }

    public void setDef(Integer def) {
        this.def = def;
    }

    public Integer getSpd() {
        return spd;
    }

    public void setSpd(Integer spd) {
        this.spd = spd;
    }

    public Integer getHp() {
        return hp;
    }

    public void setHp(Integer hp) {
        this.hp = hp;
    }

    @Override
    public String toString() {
        return "Hero{" +
                "userID='" + userID + '\'' +
                ", str=" + str +
                ", def=" + def +
                ", spd=" + spd +
                ", hp=" + hp +
                ", caretaker=" + caretaker +
                '}';
    }
}
