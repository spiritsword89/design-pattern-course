package com.topedu.Proxy.statics;

import java.util.Date;

public class ScheduledProxy implements ScheduledJob {

    private ScheduledJob scheduledJob;

    public ScheduledProxy(ScheduledJob scheduledJob) {
        this.scheduledJob = scheduledJob;
    }

    @Override
    public void schedule() {
        System.out.println("Start time: " + new Date());
        scheduledJob.schedule();
    }
}
