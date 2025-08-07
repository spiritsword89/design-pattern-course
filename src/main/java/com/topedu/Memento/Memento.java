package com.topedu.Memento;

public class Memento {

    private Integer str;
    private Integer def;

    public Memento(Integer str, Integer def) {
        this.str = str;
        this.def = def;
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
}
