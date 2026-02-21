package com.hello.demo.model;

public class Appointment {
    private Long id;
    private String customerName;
    private String serviceName;
    private String date;
    private String time;

    public Appointment() {
    }

    public Appointment(Long id, String customerName, String serviceName, String date, String time) {
        this.id = id;
        this.customerName = customerName;
        this.serviceName = serviceName;
        this.date = date;
        this.time = time;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }
}
