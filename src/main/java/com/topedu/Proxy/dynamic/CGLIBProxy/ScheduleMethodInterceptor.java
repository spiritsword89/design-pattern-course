package com.topedu.Proxy.dynamic.CGLIBProxy;

import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import java.lang.reflect.Method;
import java.util.Date;

public class ScheduleMethodInterceptor implements MethodInterceptor {

    private Object target;

    public ScheduleMethodInterceptor(Object target) {
        this.target = target;
    }

    @Override
    public Object intercept(Object o, Method method, Object[] objects, MethodProxy methodProxy) throws Throwable {
        System.out.println("The scheduled job is running: " + new Date());
        return method.invoke(target, objects);
    }
}
