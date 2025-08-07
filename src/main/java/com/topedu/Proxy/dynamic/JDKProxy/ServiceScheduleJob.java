package com.topedu.Proxy.dynamic.JDKProxy;

public class ServiceScheduleJob implements ScheduledJob{
    @Override
    public void schedule() {
        System.out.println("Schedule Job is running");
    }

    @Override
    public void pause() {
        System.out.println("Schedule Job is paused");
    }
}
