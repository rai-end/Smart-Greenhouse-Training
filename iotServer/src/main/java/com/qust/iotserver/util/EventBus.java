package com.qust.iotserver.util;

import java.util.ArrayList;
import java.util.List;

// Java的23种设计模式   单例、观察者、工厂、适配器......
// Java的观察者模式
public class EventBus { // 主要用于两个类之间的通信！
    List<Observer> observerList = new ArrayList<>();
    public int length = 0, index = 0;
    public static EventBus bus = null;
    //讲一下synchronized
    public synchronized static EventBus getDefault() {
        if (bus == null) {
            bus = new EventBus();
        }
        return bus;
    }

    public void register(Observer observer) {
        observerList.add(observer);
        length = observerList.size();
    }
    public void unregister(Observer observer) {
        observerList.remove(observer);
        length = observerList.size();
        index--;
    }
    public void postUpdate(String msg) {
        for (index = 0; index < length; index++) {
            observerList.get(index).update(msg);
        }
    }
}
