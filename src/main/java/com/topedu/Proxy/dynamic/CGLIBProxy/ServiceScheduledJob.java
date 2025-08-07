package com.topedu.Proxy.dynamic.CGLIBProxy;


public class ServiceScheduledJob implements ScheduledJob {
    @Override
    public void schedule() {
        System.out.println("CGLIB scheduled job is running.");
    }

    @Override
    public void pause() {
        System.out.println("CGLIB scheduled job is paused.");
    }
}
