package com.topedu.Proxy.dynamic.JDKProxy;

public class JDKProxyClient {
    public static void main(String[] args) {
        ProxyFactory proxyFactory = new ProxyFactory(new ServiceScheduleJob());
        ScheduledJob proxy = (ScheduledJob) proxyFactory.getProxy();
        proxy.schedule();
        proxy.pause();
        System.out.println(proxy.getClass());
    }
}
