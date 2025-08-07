package com.topedu.ChainOfResponsibility;

public class CustomerService {
    public static void main(String[] args) {
        JuniorStaffSupport juniorStaffSupport = new JuniorStaffSupport("Level 1 Support");
        SeniorManagerSupport seniorManagerSupport = new SeniorManagerSupport("Level 2 Support");
        DevelopmentSupport developmentSupport = new DevelopmentSupport("Level 3 Support");

        juniorStaffSupport.setNextHandler(seniorManagerSupport);
        seniorManagerSupport.setNextHandler(developmentSupport);
        developmentSupport.setNextHandler(juniorStaffSupport);

        SupportTask task = new SupportTask("Robert", 4, "I can't download the teaching materials");

        juniorStaffSupport.process(task);
    }
}
