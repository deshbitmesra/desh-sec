package com.desh.sec.model;

public class HealthStatus {
    private String status;
    public HealthStatus(String up) {
        this.status = up;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
