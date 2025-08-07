package com.topedu.Prototype.part4;

import java.io.Serializable;

public class MyDeepCloneConfig implements Cloneable, Serializable {
    public String cloneName;
    public String cloneClass;

    public MyDeepCloneConfig(String cloneName, String cloneClass) {
        this.cloneName = cloneName;
        this.cloneClass = cloneClass;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        try {
            return (MyDeepCloneConfig) super.clone();
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }
}
