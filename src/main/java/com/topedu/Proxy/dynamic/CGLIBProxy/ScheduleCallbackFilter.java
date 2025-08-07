package com.topedu.Proxy.dynamic.CGLIBProxy;

import net.sf.cglib.proxy.CallbackFilter;

import java.lang.reflect.Method;

public class ScheduleCallbackFilter implements CallbackFilter {
    @Override
    public int accept(Method method) {
        if (method.getName().equalsIgnoreCase("schedule")) {
            return 0;
        } else if (method.getName().equalsIgnoreCase("pause")) {
            return 1;
        }

        return 0;
    }
}
