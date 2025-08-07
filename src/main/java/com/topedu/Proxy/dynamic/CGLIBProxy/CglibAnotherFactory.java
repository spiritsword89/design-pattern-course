package com.topedu.Proxy.dynamic.CGLIBProxy;

import net.sf.cglib.proxy.Callback;
import net.sf.cglib.proxy.Enhancer;


public class CglibAnotherFactory {

    public Object getProxy(Object target) {
        ScheduleMethodInterceptor scheduleMethodInterceptor = new ScheduleMethodInterceptor(target);
        PauseMethodInterceptor pauseMethodInterceptor = new PauseMethodInterceptor(target);
        Enhancer enhancer = new Enhancer();
        enhancer.setSuperclass(target.getClass());
        enhancer.setCallbacks(new Callback[]{scheduleMethodInterceptor, pauseMethodInterceptor});
        enhancer.setCallbackFilter(new ScheduleCallbackFilter());

        return enhancer.create();
    }
}
