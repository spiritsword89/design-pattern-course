package com.topedu.Proxy.dynamic.JDKProxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Date;

public class ProxyFactory {

    private Object target;

    public ProxyFactory(Object target) {
        this.target = target;
    }

    /**
     * ClassLoader loader,
     * Class<?>[] interfaces,
     * InvocationHandler h
     * @return
     */
    public Object getProxy() {
        return Proxy.newProxyInstance(target.getClass().getClassLoader(), target.getClass().getInterfaces(), new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

                if(method.getName().equalsIgnoreCase("schedule")) {
                    System.out.println(" Scheduled Job starts: " + new Date());
                } else if (method.getName().equalsIgnoreCase("pause")) {
                    System.out.println(" Scheduled Job is paused: " + new Date());
                }
                method.invoke(target, args);

                return null;
            }
        });
    }
}
