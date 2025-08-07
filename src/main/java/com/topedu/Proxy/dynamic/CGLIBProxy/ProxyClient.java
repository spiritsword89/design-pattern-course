package com.topedu.Proxy.dynamic.CGLIBProxy;

import java.security.Provider;

public class ProxyClient {
    public static void main(String[] args) {
        ServiceScheduledJob serviceScheduledJob = new ServiceScheduledJob();
//        CglibFactory cglibFactory = new CglibFactory(serviceScheduledJob);
//        ServiceScheduledJob proxy = (ServiceScheduledJob) cglibFactory.getProxy();
//        proxy.schedule();

        CglibAnotherFactory cglibAnotherFactory = new CglibAnotherFactory();
        ServiceScheduledJob proxy = (ServiceScheduledJob) cglibAnotherFactory.getProxy(serviceScheduledJob);
//        proxy.schedule();
        proxy.pause();
    }
}
