package com.topedu.Memento;

import java.util.HashMap;
import java.util.Map;

public class Caretaker {

    private Map<String, Memento> mementoMap = new HashMap<>();

    private Map<String, Map<Long, Memento>> timeMementoMap = new HashMap();

    public void addMemento(String userId, Memento memento) {
        mementoMap.put(userId, memento);
    }

    public void addMemento(String userId, Memento memento, Long time) {
        if (!timeMementoMap.containsKey(userId)) {
            HashMap<Long, Memento> map = new HashMap<>();
            timeMementoMap.put(userId, map);
        }

        timeMementoMap.get(userId).put(time, memento);
    }

    public Memento getMementoByUserId(String userId) {
        return mementoMap.get(userId);
    }
}
