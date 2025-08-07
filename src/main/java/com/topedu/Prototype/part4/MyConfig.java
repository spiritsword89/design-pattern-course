package com.topedu.Prototype.part4;

import java.io.*;

public class MyConfig implements Cloneable, Serializable {
    String name;
    public MyDeepCloneConfig myDeepCloneConfig;

    public MyConfig(String name) {
        this.name = name;
    }

    // Deep Copy 1
//    @Override
//    protected Object clone() throws CloneNotSupportedException {
//        MyConfig myConfig = (MyConfig) super.clone();
//        myConfig.myDeepCloneConfig = (MyDeepCloneConfig) myDeepCloneConfig.clone();
//        return myConfig;
//    }


    @Override
    protected Object clone() throws CloneNotSupportedException {
        ByteArrayOutputStream out = null;
        ObjectOutputStream objOut = null;
        ByteArrayInputStream input = null;
        ObjectInputStream objIn = null;

        try {
            out = new ByteArrayOutputStream();
            objOut = new ObjectOutputStream(out);
            objOut.writeObject(this);

            input = new ByteArrayInputStream(out.toByteArray());
            objIn = new ObjectInputStream(input);

            return (MyConfig) objIn.readObject();

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                out.close();
                objOut.close();
                input.close();
                objIn.close();

            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public String toString() {
        return "MyConfig{" +
                "name='" + name + '\'' +
                ", myDeepCloneConfig=" + myDeepCloneConfig.hashCode() +
                '}';
    }
}
