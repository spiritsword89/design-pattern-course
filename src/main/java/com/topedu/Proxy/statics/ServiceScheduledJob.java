package com.topedu.Proxy.statics;

public class ServiceScheduledJob implements ScheduledJob {
    @Override
    public void schedule() {
        System.out.println("The service is now working...");
    }
}
