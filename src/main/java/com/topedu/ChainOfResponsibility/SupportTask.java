package com.topedu.ChainOfResponsibility;

public class SupportTask {
    private String clientName;
    private Integer level;
    private String description;

    public SupportTask(String clientName, Integer level, String description) {
        this.clientName = clientName;
        this.level = level;
        this.description = description;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
