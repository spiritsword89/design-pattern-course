package com.topedu.Proxy.statics;

public class StaticProxyClient {
    public static void main(String[] args) {
        ServiceScheduledJob serviceScheduledJob = new ServiceScheduledJob();
        ScheduledProxy scheduledProxy = new ScheduledProxy(serviceScheduledJob);
        scheduledProxy.schedule();
    }
}
